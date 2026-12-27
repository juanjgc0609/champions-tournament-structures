package ui;

import model.Controller;
import model.Team;
import model.Match;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Main class for UEFA Champions League Management System.
 * Provides a simple text interface to register teams, matches,
 * manage match queue, undo actions, and show rankings.
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Controller controller = new Controller();
        System.out.println("Welcome to the UEFA Champions League Management System!");
        while (true) {
            try {
                System.out.println("\nUEFA Champions League - Menu");
                System.out.println("1. Register Team");
                System.out.println("2. Register Match");
                System.out.println("3. Undo Last Action");
                System.out.println("4. Create the order of matches for the next matchday ");
                System.out.println("5. Show the order of matches for the next matchday ");
                System.out.println("6. Show Rankings");
                System.out.println("7. Exit");
                System.out.print("Select an option: ");

                int option;
                try {
                    option = scanner.nextInt();
                    scanner.nextLine();
                } catch (InputMismatchException e) {
                    System.out.println("Please enter a valid number.");
                    scanner.nextLine();
                    continue;
                }

                switch (option) {
                    case 1:
                        System.out.print("Enter team name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter country: ");
                        String country = scanner.nextLine();
                        System.out.print("Enter number of titles: ");
                        int titles = scanner.nextInt();
                        System.out.print("Enter UEFA coefficient: ");
                        double coefficient = scanner.nextDouble();
                        scanner.nextLine();

                        System.out.println(controller.registerTeam(name, country, titles, coefficient));
                        break;

                    case 2:
                        System.out.print("Enter local team name: ");
                        String local = scanner.nextLine();
                        System.out.print("Enter visitor team name: ");
                        String visitor = scanner.nextLine();
                        System.out.print("Enter local goals: ");
                        int localGoals = scanner.nextInt();
                        System.out.print("Enter visitor goals: ");
                        int visitorGoals = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter match date (YYYY-MM-DD): ");
                        String matchDate = scanner.nextLine();

                        Team localTeam = controller.searchTeam(local);
                        Team visitorTeam = controller.searchTeam(visitor);

                        System.out.println(controller.registerMatch(localTeam, visitorTeam, localGoals, visitorGoals, matchDate));
                        break;

                    case 3:
                        String result = controller.undoAction();
                        System.out.println(result);
                        break;

                    case 4:
                        System.out.print("Enter local team name: ");
                        String localQ = scanner.nextLine().trim();
                        System.out.print("Enter visitor team name: ");
                        String visitorQ = scanner.nextLine().trim();

                        if (localQ.isEmpty() || visitorQ.isEmpty()) {
                            System.out.println("Team names cannot be empty.");
                            break;
                        }

                        try {
                            Match scheduled = controller.scheduleMatch(localQ, visitorQ);
                            System.out.println("Match scheduled: " + scheduled);

                            List<Match> upcomingMatches = controller.getMatchesInQueue();
                            System.out.println("Matches scheduled for next matchday:");
                            int jornada = 1;
                            for (Match m : upcomingMatches) {
                                System.out.println("Matchday " + jornada++ + ": " + m);
                            }
                        } catch (IllegalArgumentException ex) {
                            System.out.println("Error: " + ex.getMessage());
                        }
                        break;

                    case 5:

                        List<Match> upcomingMatches = controller.getMatchesInQueue();
                        System.out.println("Matches scheduled for next matchday:");
                        int jornada = 1;
                        for (Match m : upcomingMatches) {
                            System.out.println("Matchday " + jornada++ + ": " + m);
                        }
                        break;


                    case 6:
                        List<Team> ranking = controller.showRanking();
                        System.out.println("UEFA Rankings:");
                        for (int i = 0; i < ranking.size(); i++) {
                            System.out.println((i + 1) + ". " + ranking.get(i));
                        }
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }
}
