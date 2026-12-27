import model.Controller;
import org.junit.jupiter.api.Test;
import ui.Main;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private String runWith(Controller controller, String input) {
        PrintStream original = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out, true));
        try {
            new Main(new Scanner(input), controller).run();
        } finally {
            System.setOut(original);
        }
        return out.toString();
    }

    @Test
    public void testErrorDoesNotSwallowTheNextOption() {
        Controller controller = new Controller();
        String input = String.join("\n",
                "1", "Real Madrid", "Spain", "14", "100.5",
                "1", "Real Madrid", "Spain", "14", "100.5",
                "1", "PSG", "France", "0", "96",
                "7", "");
        String output = runWith(controller, input);
        assertTrue(output.contains("Error: Team already exists"));
        assertNotNull(controller.searchTeam("PSG"));
    }

    @Test
    public void testInvalidNumberIsAskedAgain() {
        Controller controller = new Controller();
        String output = runWith(controller, String.join("\n", "x", "1", "Inter", "Italy", "three", "3", "90,5", "7", ""));
        assertTrue(output.contains("Please enter a valid whole number."));
        assertEquals(90.5, controller.searchTeam("Inter").getCoefficientUEFA());
    }

    @Test
    public void testClosedInputEndsTheProgram() {
        String output = runWith(new Controller(), "1\nInter\n");
        assertTrue(output.contains("Exiting..."));
    }
}
