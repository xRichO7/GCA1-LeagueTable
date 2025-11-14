import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        ArrayList<TeamRecords> teamList = new ArrayList<>();

        Scanner fileScanner = new Scanner(new File("TeamRecord.csv"));

        if (fileScanner.hasNextLine()) {
            fileScanner.nextLine();
        }

        while (fileScanner.hasNext()) {
            TeamRecords team = new TeamRecords();
            team.setTeamName(fileScanner.next());
            team.setMatchesPlayed(fileScanner.nextInt());
            team.setWins(fileScanner.nextInt());
            team.setSponsored(fileScanner.nextBoolean());
            teamList.add(team);
        }

        Scanner input = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {

            System.out.println("=== FOOTBALL MENU ===");
            System.out.println("1. Display all teams");
            System.out.println("2. Display teams with more than 3 wins");
            System.out.println("3. Display all details");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();

            if (choice == 1) {
                System.out.println("--- ALL TEAMS ---");
                for (TeamRecords t : teamList) {
                    System.out.println(t.getTeamName());
                }
            }

            if (choice == 2) {
                System.out.println("--- TEAMS WITH MORE THAN 3 WINS ---");
                for (TeamRecords t : teamList) {
                    if (t.getWins() > 3) {
                        System.out.println(t.getTeamName());
                    }
                }
            }

            if (choice == 3) {
                System.out.println("\n--- ALL TEAM DETAILS ---");
                for (TeamRecords t : teamList) {
                    System.out.println(t);
                }
            }

            if (choice == 0) {
                System.out.println("Exiting...");
            }

            if (choice < 0 || choice > 3) {
                System.out.println("Invalid choice, try again.");
            }
        }
    }
}