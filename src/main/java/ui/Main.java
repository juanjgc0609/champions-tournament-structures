package ui;

import model.Controller;
import model.Match;
import model.Team;

import java.util.List;
import java.util.Scanner;

/**
 * Main class for UEFA Champions League Management System.
 * Provides a simple text interface to register teams, matches,
 * manage match queue, undo actions, and show rankings.
 * Every value is read as a whole line, so a wrong entry is asked again
 * instead of leaving unread input behind.
 */
public class Main {

    private final Scanner scanner;
    private final Controller controller;

    public Main(Scanner scanner, Controller controller) {
        this.scanner = scanner;
        this.controller = controller;
    }

    public static void main(String[] args) {
        new Main(new Scanner(System.in), new Controller()).run();
    }

    /**
     * Shows the menu until the user exits or the input ends.
     */
    public void run() {
        System.out.println("Welcome to the UEFA Champions League Management System!");
        while (true) {
            System.out.println("\nUEFA Champions League - Menu");
            System.out.println("1. Register Team");
            System.out.println("2. Register Match");
            System.out.println("3. Undo Last Action");
            System.out.println("4. Create the order of matches for the next matchday");
            System.out.println("5. Show the order of matches for the next matchday");
            System.out.println("6. Show Rankings");
            System.out.println("7. Exit");

            Integer option = readInt("Select an option: ");
            if (option == null || option == 7) {
                System.out.println("Exiting...");
                return;
            }
            try {
                switch (option) {
                    case 1 -> registerTeam();
                    case 2 -> registerMatch();
                    case 3 -> System.out.println(controller.undoAction());
                    case 4 -> scheduleMatch();
                    case 5 -> printQueue();
                    case 6 -> printRanking();
                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (EndOfInputException e) {
                System.out.println("Exiting...");
                return;
            }
        }
    }

    private void registerTeam() {
        String name = readText("Enter team name: ");
        String country = readText("Enter country: ");
        int titles = requireInt("Enter number of titles: ");
        double coefficient = requireDouble("Enter UEFA coefficient: ");
        System.out.println(controller.registerTeam(name, country, titles, coefficient));
    }

    private void registerMatch() {
        Team localTeam = controller.searchTeam(readText("Enter local team name: "));
        Team visitorTeam = controller.searchTeam(readText("Enter visitor team name: "));
        if (localTeam == null || visitorTeam == null) {
            throw new IllegalArgumentException("One or both teams do not exist.");
        }
        int localGoals = requireInt("Enter local goals: ");
        int visitorGoals = requireInt("Enter visitor goals: ");
        String matchDate = readText("Enter match date (YYYY-MM-DD): ");
        System.out.println(controller.registerMatch(localTeam, visitorTeam, localGoals, visitorGoals, matchDate));
    }

    private void scheduleMatch() {
        String local = readText("Enter local team name: ");
        String visitor = readText("Enter visitor team name: ");
        if (local.isEmpty() || visitor.isEmpty()) {
            System.out.println("Team names cannot be empty.");
            return;
        }
        Match scheduled = controller.scheduleMatch(local, visitor);
        System.out.println("Match scheduled: " + scheduled);
        printQueue();
    }

    private void printQueue() {
        List<Match> upcomingMatches = controller.getMatchesInQueue();
        System.out.println("Matches scheduled for next matchday:");
        int order = 1;
        for (Match m : upcomingMatches) {
            System.out.println(order++ + ". " + m);
        }
    }

    private void printRanking() {
        List<Team> ranking = controller.showRanking();
        System.out.println("UEFA Rankings:");
        for (int i = 0; i < ranking.size(); i++) {
            System.out.println((i + 1) + ". " + ranking.get(i));
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new EndOfInputException();
        }
        return scanner.nextLine().trim();
    }

    private Integer readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return null;
            }
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private int requireInt(String prompt) {
        Integer value = readInt(prompt);
        if (value == null) {
            throw new EndOfInputException();
        }
        return value;
    }

    private double requireDouble(String prompt) {
        while (true) {
            String text = readText(prompt).replace(',', '.');
            try {
                return Double.parseDouble(text);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    /** Signals that standard input was closed in the middle of a prompt. */
    private static class EndOfInputException extends RuntimeException {
    }
}