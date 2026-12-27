import model.Team;
import model.Action;
import structures.OurHashTable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ActionTest {
    private OurHashTable<String, Team> tableTeams;

    @BeforeEach
    public void setUp() {
        tableTeams = new OurHashTable<>();
    }

    //Test execute
    @Test
    public void testExecuteInsertTeam() {
        Team team = new Team("Arsenal", "England", 3, 80.0);
        Action<Team> action = new Action<>("insert_team", team, tableTeams);

        action.execute();

        assertEquals(team, tableTeams.get("Arsenal"));
    }

    @Test
    public void testExecuteTableWithOtherData() {
        Team existing = new Team("Boca", "Argentina", 5, 72.0);
        tableTeams.put("Boca", existing);

        Team newTeam = new Team("River", "Argentina", 4, 74.0);
        Action<Team> action = new Action<>("insert_team", newTeam, tableTeams);

        action.execute();
        assertEquals(newTeam, tableTeams.get("River"));
        assertEquals(existing, tableTeams.get("Boca"));
    }

    @Test
    public void testExecuteUnknownActionType() {
        Team team = new Team("Arsenal", "England", 3, 80.0);
        Action<Team> action = new Action<>("invalid_type", team, tableTeams);
        action.execute();
        assertTrue(tableTeams.isEmpty());
    }

    @Test
    public void testExecuteDuplicateKeySameContent() {
        Team team1 = new Team("Zenit", "Russia", 3, 70.0);
        Team team2 = new Team("Zenit", "Russia", 3, 70.0);

        Action<Team> action1 = new Action<>("insert_team", team1, tableTeams);
        Action<Team> action2 = new Action<>("insert_team", team2, tableTeams);

        action1.execute();
        action2.execute();

        assertEquals("Russia", tableTeams.get("Zenit").getCountry());
        assertEquals(1, tableTeams.values().size());
    }


    //Test undo
    @Test
    public void testUndoRemoveTeam() {
        Team team = new Team("City", "England", 4, 92.5);
        Action<Team> action = new Action<>("insert_team", team, tableTeams);

        action.execute();
        action.undo();
        assertNull(tableTeams.get("City"));
    }

    @Test
    public void testUndoAlreadyRemoved() {
        Team team = new Team("Ajax", "Netherlands", 4, 85.0);
        Action<Team> action = new Action<>("insert_team", team, tableTeams);

        action.execute();
        tableTeams.remove("Ajax");
        action.undo();
        assertNull(tableTeams.get("Ajax"));
    }

    @Test
    public void testUndoMultipleActionsInReverseOrder() {
        Team teamA = new Team("Barcelona", "Spain", 5, 90.0);
        Team teamB = new Team("Bayern", "Germany", 6, 95.0);
        Team teamC = new Team("Liverpool", "England", 4, 88.0);

        Action<Team> action1 = new Action<>("insert_team", teamA, tableTeams);
        Action<Team> action2 = new Action<>("insert_team", teamB, tableTeams);
        Action<Team> action3 = new Action<>("insert_team", teamC, tableTeams);

        action1.execute();
        action2.execute();
        action3.execute();

        assertEquals(3, tableTeams.values().size());

        action3.undo();
        assertEquals(2, tableTeams.values().size());
        assertNull(tableTeams.get("Liverpool"));

        action2.undo();
        assertEquals(1, tableTeams.values().size());
        assertNull(tableTeams.get("Bayern"));

        action1.undo();
        assertEquals(0, tableTeams.values().size());
        assertTrue(tableTeams.isEmpty());
    }





}
