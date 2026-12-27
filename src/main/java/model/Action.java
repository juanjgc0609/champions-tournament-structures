package model;
import structures.OurHashTable;
import structures.OurQueue;
import structures.Node;

public class Action<T>{
    private String type;
    private T data;
    private OurHashTable<String, ?> hashTable;
    private OurQueue<Match> matchQueue;
    private Team localTeamBeforeMatch;
    private Team visitorTeamBeforeMatch;

    public Action(String type, T data, OurHashTable<String, ?> hashTable) {
        this.type = type;
        this.data = data;
        this.hashTable = hashTable;
        this.matchQueue = null;
        this.localTeamBeforeMatch = null;
        this.visitorTeamBeforeMatch = null;
    }
    public Action(String type, T data, OurQueue<Match> queue) {
        this.type = type;
        this.data = data;
        this.hashTable = null;
        this.matchQueue = queue;
        this.localTeamBeforeMatch = null;
        this.visitorTeamBeforeMatch = null;
    }


    /**
     * Executes the stored action based on its type and associated data.
     *
     * Precondition: The type and data must be properly initialized. The
     * corresponding hash table or queue must not be null when required by the action.
     * Postcondition: The action is applied: teams or matches are inserted into the hash table,
     * matches are added to or removed from the queue, and team stats are updated if necessary.
     *
     * @throws ClassCastException If the data type does not match the expected type for the action.
     */
    public void execute() {
        if ("insert_team".equals(type) && data instanceof Team) {
            @SuppressWarnings("unchecked")
            OurHashTable<String, Team> teamTable = (OurHashTable<String, Team>) hashTable;
            Team team = (Team) data;
            teamTable.put(team.getName(), team);
        } else if ("insert_match".equals(type) && data instanceof Match) {
            @SuppressWarnings("unchecked")
            OurHashTable<String, Match> matchTable = (OurHashTable<String, Match>) hashTable;
            Match match = (Match) data;
            matchTable.put(match.getKeyInfo(), match);

            localTeamBeforeMatch = match.getLocalTeam();
            visitorTeamBeforeMatch = match.getVisitorTeam();
            match.updateTeamStats();
        } else if ("ADD_MATCH_TO_QUEUE".equals(type) && data instanceof Match && matchQueue != null) {
            Match match = (Match) data;
            matchQueue.enqueue(match);
        } else if ("DEQUEUE_MATCH".equals(type) && data instanceof Match && matchQueue != null) {
            matchQueue.dequeue();
        }
    }


    /**
     * Undoes the previously executed action, restoring the state before execution.
     *
     * Precondition: The type and data must match a previously executed action. The corresponding hash table or queue must not be null when required by the action.
     * Postcondition: The effects of the action are reversed: teams or matches are removed from the hash table, matches are removed from or reinserted into the queue, and team stats are restored if modified.
     *
     * @throws ClassCastException If the data type does not match the expected type for the action.
     */
    public void undo() {
        if ("insert_team".equals(type) && data instanceof Team) {
            @SuppressWarnings("unchecked")
            OurHashTable<String, Team> teamTable = (OurHashTable<String, Team>) hashTable;
            Team team = (Team) data;
            teamTable.remove(team.getName());
        } else if ("insert_match".equals(type) && data instanceof Match) {
            @SuppressWarnings("unchecked")
            OurHashTable<String, Match> matchTable = (OurHashTable<String, Match>) hashTable;
            Match match = (Match) data;
            matchTable.remove(match.getKeyInfo());

            localTeamBeforeMatch.restorePreviousStats();
            visitorTeamBeforeMatch.restorePreviousStats();
        }  else if ("ADD_MATCH_TO_QUEUE".equals(type) && data instanceof Match && matchQueue != null) {
            OurQueue<Match> tempQueue = new OurQueue<>();
            Match removed = null;

            while (!matchQueue.isEmpty()) {
                Node<Match> currentNode = matchQueue.dequeue();
                Match current = currentNode.getData();
                if (matchQueue.isEmpty()) {
                    removed = current;
                    break;
                }
                tempQueue.enqueue(current);
            }

            while (!tempQueue.isEmpty()) {
                Node<Match> node = tempQueue.dequeue();
                matchQueue.enqueue(node.getData());
            }

        } else if ("DEQUEUE_MATCH".equals(type) && data instanceof Match && matchQueue != null) {
            Match match = (Match) data;
            matchQueue.enqueue(match);
        }
    }

    public String getType(){
        return type;
    }

    public T getData(){
        return data;
    }

}
