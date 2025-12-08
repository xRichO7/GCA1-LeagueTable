import static org.junit.Assert.*;
import org.junit.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;

public class TeamRecordsTest {

    private TeamRecords t1 = new TeamRecords(
            "Arsenal", "Premier", 10, 0.70, true,
            LocalDate.of(1886, 12, 1),
            LocalDateTime.of(2024, 1, 1, 12, 0)
    );

    private TeamRecords t2 = new TeamRecords(
            "Chelsea", "Premier", 12, 0.50, false,
            LocalDate.of(1905, 3, 10),
            LocalDateTime.of(2024, 2, 1, 12, 0)
    );

    private TeamRecords t3 = new TeamRecords(
            "Brentford", "Premier", 14, 0.60, true,
            LocalDate.of(1889, 10, 10),
            LocalDateTime.of(2024, 3, 1, 12, 0)
    );

    @Test
    public void testAlphabeticalSort() {
        ArrayList<TeamRecords> list = new ArrayList<>();
        list.add(t1);
        list.add(t2);
        list.add(t3);

        Collections.sort(list); 

        assertEquals("Arsenal", list.get(0).getTeamName());
        assertEquals("Brentford", list.get(1).getTeamName());
        assertEquals("Chelsea", list.get(2).getTeamName());
    }

    @Test
    public void testSortWinRate() {
        ArrayList<TeamRecords> list = new ArrayList<>();
        list.add(t1);
        list.add(t2);
        list.add(t3);

        list.sort((a, b) -> Double.compare(b.getWinRate(), a.getWinRate()));

        assertEquals(0.70, list.get(0).getWinRate(), 0.001);
        assertEquals(0.60, list.get(1).getWinRate(), 0.001);
        assertEquals(0.50, list.get(2).getWinRate(), 0.001);
    }

    @Test
    public void testFoundedDateSort() {
        ArrayList<TeamRecords> list = new ArrayList<>();
        list.add(t1);
        list.add(t2);
        list.add(t3);

        list.sort((a, b) -> a.getFoundedDate().compareTo(b.getFoundedDate()));

        assertEquals(LocalDate.of(1886, 12, 1), list.get(0).getFoundedDate());
        assertEquals(LocalDate.of(1889, 10, 10), list.get(1).getFoundedDate());
        assertEquals(LocalDate.of(1905, 3, 10), list.get(2).getFoundedDate());
    }

    @Test
    public void testSearchTeam() {
        ArrayList<TeamRecords> list = new ArrayList<>();
        list.add(t1);
        list.add(t2);
        list.add(t3);

        String toFind = "chelsea";
        TeamRecords result = null;

        for (TeamRecords t : list) {
            if (t.getTeamName().equalsIgnoreCase(toFind)) {
                result = t;
                break;
            }
        }

        assertNotNull(result);
        assertEquals("Chelsea", result.getTeamName());
    }

    @Test
    public void testToStringSimple() {
        String text = t1.toString();
        assertTrue(text.contains("Arsenal"));
        assertTrue(text.contains("Premier"));
    }
}


 @Test
    void testDuplicateTeams() {
        TeamRecords a1 = new TeamRecords(
                "Arsenal", "Premier", 10, 0.70, true,
                LocalDate.of(1886, 12, 1),
                LocalDateTime.of(2024, 1, 1, 12, 0)
        );

        TeamRecords a2 = new TeamRecords(
                "Arsenal", "Championship", 15, 0.40, false,
                LocalDate.of(1900, 5, 5),
                LocalDateTime.of(2024, 2, 1, 12, 0)
        );

        assertEquals(a1, a2);
        assertEquals(a1.hashCode(), a2.hashCode());


        assertNotEquals(t1, t2);
        assertNotEquals(null, t1);
        assertNotEquals(new Object(), t1);
    }

