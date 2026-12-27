package model;

import structures.*;
import java.util.List;

public class Controller {

    private OurHashTable<String, Team> tableTeams;
    private OurHashTable<String, Match> matches;
    private OurQueue<Match> matchQueue;
    private OurPriorityQueue<Team> teamRanking;
    private OurStack<Action<?>> stackActions;
    /**
     * Initializes the controller and the underlying data structures.
     */
    public Controller() {
        tableTeams = new OurHashTable<>();
        matches = new OurHashTable<>();
        matchQueue = new OurQueue<>();
        teamRanking = new OurPriorityQueue<>();
        stackActions = new OurStack<>();
    }

    /**
     * Registers a new team in the system and stores it in the hash table.
     *
     * Precondition: The team should not already exist in the system.
     * Postcondition: The team is added to the hash table and stored in the system.
     *
     * @param name Name of the team.
     * @param country Country the team represents.
     * @param numberOfTitles Number of titles won by the team.
     * @param coefficientUEFA UEFA coefficient of the team.
     * @return A message indicating that the team has been successfully registered.
     * @throws IllegalArgumentException If the name is blank, the team already exists, or if negative values for number of titles or coefficient are provided.
     */
    public String registerTeam(String name, String country, int numberOfTitles, double coefficientUEFA) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }
        String teamName = name.trim();
        if (tableTeams.get(teamName) != null) {
            throw new IllegalArgumentException("Team already exists");
        }
        if (numberOfTitles < 0 || coefficientUEFA < 0) {
            throw new IllegalArgumentException("Please do not enter negative values");
        }

        Team newTeam = new Team(teamName, country == null ? "" : country.trim(), numberOfTitles, coefficientUEFA);
        Action<Team> action = new Action<>("insert_team", newTeam, tableTeams);
        action.execute();
        stackActions.push(action);
        return "Team registered successfully";
    }


    /**
     * Searches for a team by its name.
     *
     * Precondition: The system should be initialized with teams.
     * Postcondition: Returns the team corresponding to the name if it exists, otherwise null.
     *
     * @param name Name of the team to search for.
     * @return The team object if found, otherwise null.
     */
    public Team searchTeam(String name) {
        return tableTeams.get(name);
    }

    /**
     * Returns a list of all teams ranked from best to worst based on their priority queue.
     *
     * Precondition: Teams must be available in the system.
     * Postcondition: Returns a list of teams ordered from best to worst.
     *
     * @return A list of teams ordered by their rank.
     */
    public List<Team> showRanking() {
        OurPriorityQueue<Team> rankingQueue = new OurPriorityQueue<>();
        List<Team> listaEquipos = tableTeams.values();
        for (Team e : listaEquipos) {
            rankingQueue.insert(e);
        }

        List<Team> ranking = new java.util.ArrayList<>();
        while (!rankingQueue.isEmpty()) {
            ranking.add(rankingQueue.extractMax());
        }
        return ranking;
    }


    /**
     * Registers a match between two teams in the system.
     *
     * Precondition: Both teams must exist in the system.
     * Postcondition: The match is registered and the teams' previous points are saved.
     *
     * @param localTeam The local team.
     * @param visitorTeam The visitor team.
     * @param localGoals Goals scored by the local team.
     * @param visitorGoals Goals scored by the visitor team.
     * @param date Date of the match.
     * @return A message indicating that the match has been successfully registered.
     * @throws IllegalArgumentException If any of the teams do not exist, a team plays itself, a score is negative, or the match is already registered.
     */
    public String registerMatch(Team localTeam, Team visitorTeam, int localGoals, int visitorGoals, String date) {

        if (localTeam == null || visitorTeam == null) {
            throw new IllegalArgumentException("One or both teams do not exist.");
        }
        if (localTeam.equals(visitorTeam)) {
            throw new IllegalArgumentException("A team cannot play against itself.");
        }
        if (localGoals < 0 || visitorGoals < 0) {
            throw new IllegalArgumentException("Goals cannot be negative.");
        }

        Match match = new Match(localTeam, visitorTeam, localGoals, visitorGoals, date);
        String matchKey = match.getKeyInfo();


        if (matches.get(matchKey) != null) {
            throw new IllegalArgumentException("This match is already scheduled.");
        }


        Action<Match> action = new Action<>("insert_match", match, matches);
        action.execute();
        stackActions.push(action);

        return "Match registered successfully";
    }



    /**
     * Schedules a match between two teams to be played in the next matchday.
     *
     * Precondition: Both teams must exist and the match must not be already scheduled.
     * Postcondition: The match is scheduled and added to the match queue.
     *
     * @param localTeamName Name of the local team.
     * @param visitorTeamName Name of the visitor team.
     * @return The scheduled match object.
     * @throws IllegalArgumentException If one or both teams do not exist, or if the match is already scheduled.
     */
    public Match scheduleMatch(String localTeamName, String visitorTeamName) {
        Team local = tableTeams.get(localTeamName);
        Team visitor = tableTeams.get(visitorTeamName);

        if (local == null || visitor == null) {
            throw new IllegalArgumentException("One or both teams not found.");
        }
        if (local.equals(visitor)) {
            throw new IllegalArgumentException("A team cannot play against itself.");
        }


        for (Match m : getMatchesInQueue()) {
            if ((m.getLocalTeam().getName().equals(localTeamName) && m.getVisitorTeam().getName().equals(visitorTeamName)) ||
                    (m.getLocalTeam().getName().equals(visitorTeamName) && m.getVisitorTeam().getName().equals(localTeamName))) {
                throw new IllegalArgumentException("This match is already scheduled.");
            }
        }

        Match match = new Match(local, visitor);

        Action<Match> action = new Action<>("ADD_MATCH_TO_QUEUE", match, matchQueue);
        action.execute();
        stackActions.push(action);

        return match;
    }


    /**
     * Retrieves all matches currently in the match queue without removing them.
     *
     * Precondition: The match queue must contain scheduled matches.
     * Postcondition: Returns a list of matches currently in the queue.
     *
     * @return A list of matches in the queue.
     */
    public List<Match> getMatchesInQueue() {
        List<Match> queuedMatches = new java.util.ArrayList<>();
        Node<Match> current = matchQueue.peek();

        while (current != null) {
            queuedMatches.add(current.getData());
            current = current.getNext();
        }

        return queuedMatches;
    }
    /**
     * Undoes the last action performed in the system.
     *
     * Precondition: There must be an action in the stack to undo.
     * Postcondition: The last action is undone, and the state of the system is reverted.
     *
     * @return A message indicating whether the undo was successful or if there were no actions to undo.
     */
    public String undoAction() {
        if (stackActions.isEmpty()) {
            return "Empty actions.";
        }
        stackActions.pop().undo();
        return "Action correctly undone.";
    }


}
