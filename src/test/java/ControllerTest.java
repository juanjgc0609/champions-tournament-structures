import model.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;


public class ControllerTest {
    private Controller controller;

    public void setUpEmpty() {
        controller = new Controller();
    }

    public void setUpTeams() {
        controller = new Controller();
        controller.registerTeam("Real Madrid", "Spain", 14, 100.5);
        controller.registerTeam("Manchester City", "England", 1, 99.0);
        controller.registerTeam("Barcelona", "Spain", 5, 97.5);
        controller.registerTeam("PSG", "France", 0, 96.0);
    }

    public void setUpMatches() {
        setUpTeams();
        Team realMadrid = controller.searchTeam("Real Madrid");
        Team barcelona = controller.searchTeam("Barcelona");
        Team manchesterCity = controller.searchTeam("Manchester City");
        Team psg = controller.searchTeam("PSG");

        controller.registerMatch(barcelona, psg, 1, 2, "10-04-2025");
        controller.registerMatch(realMadrid, manchesterCity, 2, 1, "14-04-2025");

    }

    public void setUpMatchQueue() {
        setUpTeams();
        controller.scheduleMatch("Real Madrid", "Barcelona");
        controller.scheduleMatch("Manchester City", "PSG");
    }

    // Test registerTeam

    @Test
    public void testRegisterTeam() {
        setUpEmpty();
        controller.registerTeam("Real Madrid", "Espania", 14, 100.5);
        assertEquals("Real Madrid", controller.searchTeam("Real Madrid").getName());
    }

    @Test
    public void testRegisterTeamWithNegativeValues() {
        setUpEmpty();
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            controller.registerTeam("Inter", "Italy", -3, 75.0);
        });

        assertEquals("Please do not enter negative values", ex.getMessage());
    }

    @Test
    public void testRegisterDuplicatedTeam() {
        setUpTeams();
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            controller.registerTeam("Real Madrid", "Espania", 14, 100.5);
        });

        assertEquals("Team already exists", ex.getMessage());
    }

    // Test regiserMatch

    @Test
    public void testRegisterMatch() {
        setUpTeams();
        Team realMadrid = controller.searchTeam("Real Madrid");
        Team manchesterCity = controller.searchTeam("Manchester City");

        String result = controller.registerMatch(realMadrid, manchesterCity, 2, 1, "14-04-2025");
        assertEquals("Match registered successfully", result);
    }

    @Test
    public void testRegisterMatchWithNonexistentTeam() {
        setUpTeams();
        Team realMadrid = controller.searchTeam("Real Madrid");

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            controller.registerMatch(realMadrid, null, 2, 1, "14-04-2025");
        });

        assertEquals("One or both teams do not exist.", ex.getMessage());
    }

    @Test
    public void testRegisterDuplicateMatch() {
        setUpTeams();
        Team realMadrid = controller.searchTeam("Real Madrid");
        Team barcelona = controller.searchTeam("Barcelona");

        controller.registerMatch(realMadrid, barcelona, 2, 1, "14-04-2025");

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            controller.registerMatch(realMadrid, barcelona, 3, 2, "14-04-2025");
        });

        assertEquals("This match is already scheduled.", ex.getMessage());
    }

    //Test ScheduleMatch

    @Test
    public void testScheduleMatch() {
        setUpTeams();
        Match match = controller.scheduleMatch("Barcelona", "Real Madrid");

        List<Match> queuedMatches = controller.getMatchesInQueue();
        assertTrue(queuedMatches.contains(match));
        assertEquals("Barcelona", match.getLocalTeam().getName());
        assertEquals("Real Madrid", match.getVisitorTeam().getName());
    }

    @Test
    public void testScheduleMatchWithNonexistentTeam() {
        setUpTeams();

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            controller.scheduleMatch("Real Madrid", "Liverpool");
        });

        assertEquals("One or both teams not found.", ex.getMessage());
    }

    @Test
    public void testScheduleDuplicateMatch() {
        setUpMatchQueue();

        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            controller.scheduleMatch("Real Madrid", "Barcelona");
        });

        assertEquals("This match is already scheduled.", ex.getMessage());
    }

    //Test undoAction

    @Test
    public void testUndoAction() {
        setUpEmpty();
        controller.registerTeam("Real Madrid", "Espania", 14, 100.5);

        String result = controller.undoAction();
        assertEquals("Action correctly undone.", result);
        assertNull(controller.searchTeam("Real Madrid"));
    }

    @Test
    public void testUndoActionEmptyStack() {
        setUpEmpty();
        String result = controller.undoAction();
        assertEquals("Empty actions.", result);
    }

    @Test
    public void testUndoMultipleActions() {
        setUpEmpty();
        controller.registerTeam("Real Madrid", "Espania", 14, 100.5);
        controller.registerTeam("Barcelona", "Espania", 5, 97.5);

        String result1 = controller.undoAction();
        assertEquals("Action correctly undone.", result1);
        assertNull(controller.searchTeam("Barcelona"));

        String result2 = controller.undoAction();
        assertEquals("Action correctly undone.", result2);
        assertNull(controller.searchTeam("Real Madrid"));

        String result3 = controller.undoAction();
        assertEquals("Empty actions.", result3);
    }

    //test showRanking

    @Test
    public void testShowRanking() {
        setUpTeams();
        List<Team> ranking = controller.showRanking();

        assertEquals(4, ranking.size());
        assertEquals("Real Madrid", ranking.get(0).getName());
        assertEquals("Manchester City", ranking.get(1).getName());
        assertEquals("Barcelona", ranking.get(2).getName());
        assertEquals("PSG", ranking.get(3).getName());
    }
    @Test
    public void testShowRankingWithEmptyTeamList() {
        setUpEmpty();
        List<Team> ranking = controller.showRanking();

        assertTrue(ranking.isEmpty());
    }
    @Test
    public void testRankingChangesAfterMatches() {
        setUpTeams();
        setUpMatches();

        List<Team> initialRanking = controller.showRanking();
        int initialBarcelonaPos = findTeamPosition(initialRanking, "Barcelona");
        int initialManchesterCityPos = findTeamPosition(initialRanking, "Manchester City");

        assertTrue("", initialBarcelonaPos != -1);
        assertTrue("", initialManchesterCityPos != -1);

        Team barcelona = controller.searchTeam("Barcelona");
        Team manchesterCity = controller.searchTeam("Manchester City");
        controller.registerMatch(barcelona, manchesterCity, 3, 2, "30-04-2025");

        List<Team> updatedRanking = controller.showRanking();
        int updatedBarcelonaPos = findTeamPosition(updatedRanking, "Barcelona");
        int updatedManchesterCityPos = findTeamPosition(updatedRanking, "Manchester City");

        assertTrue("",
                updatedBarcelonaPos <= initialBarcelonaPos);

        assertTrue("",
                updatedManchesterCityPos >= initialManchesterCityPos);
    }

    private int findTeamPosition(List<Team> ranking, String teamName) {
        for (int i = 0; i < ranking.size(); i++) {
            if (ranking.get(i).getName().equals(teamName)) {
                return i;
            }
        }
        return -1;
    }
}
