import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        ArrayList<TeamRecords> teamList = new ArrayList<>();

        Scanner fileScanner = new Scanner(new File("TeamRecord.csv"));


        if (fileScanner.hasNextLine()) {
            fileScanner.nextLine();
        }

        fileScanner.useDelimiter("[,\n\r]+");

        int count = 0;

        while (fileScanner.hasNext() && count < 10) {

            String teamName = fileScanner.next();
            String league = fileScanner.next();
            int matchesPlayed = fileScanner.nextInt();
            double winRate = fileScanner.nextDouble();
            boolean sponsored = fileScanner.nextBoolean();
            String foundedDateText = fileScanner.next();
            String lastMatchDateTimeText = fileScanner.next();

            LocalDate foundedDate = LocalDate.parse(foundedDateText);
            LocalDateTime lastMatchDateTime = LocalDateTime.parse(lastMatchDateTimeText);

            TeamRecords team = new TeamRecords(
                    teamName,
                    league,
                    matchesPlayed,
                    winRate,
                    sponsored,
                    foundedDate,
                    lastMatchDateTime
            );

            teamList.add(team);
            count++;
        }

        System.out.println("Teams loaded: " + teamList.size());
        System.out.println("First few teams:");
        for (int i = 0; i < teamList.size() && i < 5; i++) {
            System.out.println(teamList.get(i));
        }

        Scanner input = new Scanner(System.in);
        int choice = -1;

        while (true) {

            System.out.println();
            System.out.println("=== FOOTBALL MENU ===");
            System.out.println("1. Display all teams");
            System.out.println("2. Display teams with win rate above 0.5");
            System.out.println("3. Display all details");
            System.out.println("4. Sort teams alphabetically");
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
                System.out.println("--- TEAMS WITH WIN RATE > 0.5 ---");
                for (TeamRecords t : teamList) {
                    if (t.getWinRate() > 0.5) {
                        System.out.println(t.getTeamName());
                    }
                }
            }

            if (choice == 3) {
                System.out.println("--- ALL TEAM DETAILS ---");
                for (TeamRecords t : teamList) {
                    System.out.println(t);
                }
            }
            if (choice ==4)
            {
                System.out.println("TEAMS SORTED ALPHABETICALLY");
                 Collections.sort(teamList); 
                for (TeamRecords t : teamList) {
                    System.out.println(t.getTeamName());
                }
            }

            if (choice == 0) {
                System.out.println("Exiting...");
                break;
            }

            if (choice < 0 || choice > 4) {
                System.out.println("Invalid choice, try again.");
            }
        }
    }
}
