import java.io.File;
import java.io.FileWriter;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;


public class Main {
    public static void main(String[] args) throws Exception {

        ArrayList<TeamRecords> teamList = new ArrayList<>();


        HashMap<String, TeamRecords> fastLookup = new HashMap<>();
        HashSet<String> leagueSet = new HashSet<>();


        Scanner fileScanner = new Scanner(new File("TeamRecord.csv"));

        if (fileScanner.hasNextLine()) {
            fileScanner.nextLine();
        }

        fileScanner.useDelimiter("[,\n\r]+");

        int count = 0;
        int successful = 0;
        int failed = 0;

        while (fileScanner.hasNext() && count < 1000) {
            try {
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
                fastLookup.put(teamName.toLowerCase(), team);
                leagueSet.add(league);
                successful++;
                count++;
            } catch (Exception e) {
                System.out.println("Skipping bad row due to error.");
                failed++;
                if (fileScanner.hasNextLine()) {
                    fileScanner.nextLine();
                }
            }
        }

        System.out.println("=== LOADING REPORT ===");
        System.out.println("Successfully loaded: " + successful);
        System.out.println("Failed to load: " + failed);
        System.out.println("Total teams in list: " + teamList.size());

        System.out.println("Teams in HashMap: " + fastLookup.size());
        System.out.println("Unique leagues: " + leagueSet.size());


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
            System.out.println("0. Quit application");
            System.out.println("1. Display all teams");
            System.out.println("2. Display teams with win rate above 0.5");
            System.out.println("3. Display all details");
            System.out.println("4. Sort teams alphabetically");
            System.out.println("5. Sort teams by highest win rate");
            System.out.println("6. Sort teams by founding date");
            System.out.println("7. Search team name");
            System.out.println("8. Search team name with HashMap");
            System.out.println("9. Show all unique leagues");
            System.out.println("10. Top 5 teams by win rate");
            System.out.println("11. Teams founded between two years");
            System.out.println("12. Export file");

            choice = getValidChoice(input);

           if (choice == 1){
               System.out.println("ALL TEAMS");

               System.out.println("How many teams to display?");
               int numTeams = input.nextInt();
               input.nextLine();

               numTeams = Math.min(numTeams, teamList.size());

               for(int i = 0; i< numTeams; i++){
                   System.out.println(teamList.get(i).getTeamName());
               }
               System.out.println("Press ENTER to continue");
               input.nextLine();
           }

            if (choice == 2) {
                System.out.println("TEAMS WITH WIN RATE > 0.5");
                for (TeamRecords t : teamList) {
                    if (t.getWinRate() > 0.5) {
                        System.out.println(t.getTeamName());
                    }
                }
                System.out.println("Press ENTER to continue");
                input.nextLine();
            }

            if (choice == 3) {
                System.out.println("ALL TEAM DETAILS");
                for (TeamRecords t : teamList) {
                    System.out.println(t);
                    System.out.println("Press ENTER to continue");
                    input.nextLine();
                }
                System.out.println("Press ENTER to continue");
                input.nextLine();
            }

            if (choice == 4) {
                System.out.println("TEAMS SORTED ALPHABETICALLY");
                Collections.sort(teamList);
                for (TeamRecords t : teamList) {
                    System.out.println(t.getTeamName());
                    System.out.println("Press ENTER to continue");
                    input.nextLine();
                }
                System.out.println("Press ENTER to continue");
                input.nextLine();
            }

            if (choice == 5) {
                System.out.println("TEAMS SORTED BY HIGHEST WIN RATE");
                Collections.sort(teamList, new Comparator<TeamRecords>() {
                    @Override
                    public int compare(TeamRecords t1, TeamRecords t2) {
                        return Double.compare(t2.getWinRate(), t1.getWinRate());
                    }
                });

                for (TeamRecords t : teamList) {
                    System.out.println(t.getTeamName() + " - Win Rate: " + t.getWinRate());
                }
            }

            if (choice == 6) {
                System.out.println("TEAMS SORTED BY FOUNDED DATE");
                Collections.sort(teamList, (t1, t2) ->
                        t1.getFoundedDate().compareTo(t2.getFoundedDate())
                );

                for (TeamRecords t : teamList) {
                    System.out.println(t.getTeamName() + " - Founded: " + t.getFoundedDate());
                }
                System.out.println("Press ENTER to continue");
                input.nextLine();
            }

            if (choice == 7) {
                System.out.print("ENTER TEAM NAME TO SEARCH: ");
                input.nextLine();

                String searchName = input.nextLine();
                boolean found = false;

                for (TeamRecords t : teamList) {
                    if (t.getTeamName().equalsIgnoreCase(searchName)) {
                        System.out.println("Team found: " + t);
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No team found with that name.");
                    System.out.println("Press ENTER to continue");
                    input.nextLine();
                }
            }
            if (choice == 8) {
                System.out.print("ENTER TEAM NAME: ");
                input.nextLine();
                String name = input.nextLine().toLowerCase();

                TeamRecords team = fastLookup.get(name);
                if (team != null)
                {
                    System.out.println("Found: " + team);
                } else
                {
                    System.out.println("Team not found.");
                }
            }

            if (choice == 9)
            {
                System.out.println("UNIQUE LEAGUES FOUND:");
                for (String league : leagueSet)
                {
                    System.out.println("- " + league);
                }
            }

            if (choice == 10) {
                System.out.println("TOP 5 TEAMS BY WIN RATE");

                teamList.sort((a, b) -> Double.compare(b.getWinRate(), a.getWinRate()));

                for (int i = 0; i < 5 && i < teamList.size(); i++) {
                    TeamRecords t = teamList.get(i);
                    System.out.println((i+1) + ". " + t.getTeamName() + " - " + t.getWinRate());
                }
            }

            if (choice == 11) {
                try {
                    System.out.print("Enter start year: ");
                    int start = input.nextInt();

                    System.out.print("Enter end year: ");
                    int end = input.nextInt();
                    input.nextLine();

                    System.out.println("TEAMS FOUNDED BETWEEN " + start + " AND " + end);

                    for (TeamRecords t : teamList) {
                        int year = t.getFoundedDate().getYear();
                        if (year >= start && year <= end) {
                            System.out.println(t.getTeamName() + " - " + year);
                        }
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid number for the year.");
                    input.nextLine();
                }
            }

            if (choice == 12) {
                System.out.println("Exporting to export.csv...");

                try (FileWriter fw = new FileWriter("export.csv")) {

                    fw.write("teamName,league,matchesPlayed,winRate,sponsored,foundedDate,lastMatchDateTime\n");

                    for (TeamRecords t : teamList) {
                        fw.write(
                                t.getTeamName() + "," +
                                        t.getLeague() + "," +
                                        t.getMatchesPlayed() + "," +
                                        t.getWinRate() + "," +
                                        t.isSponsored() + "," +
                                        t.getFoundedDate() + "," +
                                        t.getLastMatchDateTime() + "\n"
                        );
                    }

                    System.out.println("Export complete!");
                    System.out.println("Press ENTER to continue");
                    input.nextLine();

                }
            }

            if (choice == 0) {
                System.out.println("Quiting application...");
                break;
            }
        }
    }

    private static int getValidChoice(Scanner input) {
        int choice = -1;
        boolean validChoice = false;

        while (!validChoice) {
            System.out.print("Enter choice: ");
            try {
                if (input.hasNextInt()) {
                    choice = input.nextInt();
                    input.nextLine();

                    if (choice >= 0 && choice <= 12) {
                        validChoice = true;
                    } else {
                        System.out.println("Invalid choice, try again (0-12).");
                    }
                } else {
                    System.out.println("Invalid choice. Please enter a number.");
                    input.nextLine();
                }
            } catch (Exception e) {
                System.out.println("An unexpected input error occurred.");
                input.nextLine();
            }
        }
        return choice;
    }
}
