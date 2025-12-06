import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class TeamRecords implements Comparable<TeamRecords> {

    private String teamName;
    private String league;
    private int matchesPlayed;
    private double winRate;
    private boolean sponsored;
    private LocalDate foundedDate;
    private LocalDateTime lastMatchDateTime;

    public TeamRecords(String teamName,
                       String league,
                       int matchesPlayed,
                       double winRate,
                       boolean sponsored,
                       LocalDate foundedDate,
                       LocalDateTime lastMatchDateTime) 
    {
        setTeamName(teamName);
        setLeague(league);
        setMatchesPlayed(matchesPlayed);
        setWinRate(winRate);
        setSponsored(sponsored);
        setFoundedDate(foundedDate);
        setLastMatchDateTime(lastMatchDateTime);
    }

    public TeamRecords() { }

    public String getTeamName() 
    {
        return teamName;
    }

    public String getLeague() {
        return league;
    }

    public int getMatchesPlayed() 
    {
        return matchesPlayed;
    }

    public double getWinRate() 
    {
        return winRate;
    }

    public boolean isSponsored() 
    {
        return sponsored;
    }

    public LocalDate getFoundedDate() 
    {
        return foundedDate;
    }

    public LocalDateTime getLastMatchDateTime() 
    {
        return lastMatchDateTime;
    }

    public void setTeamName(String teamName)
    {
        String value = teamName == null ? "" : teamName.trim();
        if (value.length() == 0) {
            throw new IllegalArgumentException("teamName cannot be blank");
        }
        this.teamName = value;
    }

    public void setLeague(String league) {
        String value = league == null ? "" : league.trim();
        if (value.length() == 0) {
            throw new IllegalArgumentException("league cannot be blank");
        }
        this.league = value;
    }

    public void setMatchesPlayed(int matchesPlayed) {
        if (matchesPlayed < 0) {
            throw new IllegalArgumentException("matchesPlayed cannot be negative");
        }
        this.matchesPlayed = matchesPlayed;
    }

    public void setWinRate(double winRate) {
        if (winRate < 0.0 || winRate > 1.0) {
            throw new IllegalArgumentException("winRate must be between 0.0 and 1.0");
        }
        this.winRate = winRate;
    }

    public void setSponsored(boolean sponsored) {
        this.sponsored = sponsored;
    }

    public void setFoundedDate(LocalDate foundedDate) {
        if (foundedDate == null) {
            throw new IllegalArgumentException("foundedDate cannot be null");
        }
        this.foundedDate = foundedDate;
    }

    public void setLastMatchDateTime(LocalDateTime lastMatchDateTime) {
        if (lastMatchDateTime == null) {
            throw new IllegalArgumentException("lastMatchDateTime cannot be null");
        }
        this.lastMatchDateTime = lastMatchDateTime;
    }

    @Override
    public int compareTo(TeamRecords other) {
        return this.teamName.compareToIgnoreCase(other.teamName);
    }

    //Helper Methods
    public int getWins() 
    {
        return (int) Math.round(matchesPlayed * winRate);
    }

    public int getLosses()
    {
        return matchesPlayed - getWins();
    }
    
    public int getAge() 
    {
        return LocalDate.now().getYear() - foundedDate.getYear();
    }
    
    public boolean isOldTeam()
    {
        return getAge() > 100;
    }
    
    public String getWinPercent() 
    {
        return (winRate * 100) + "%";
    }
    
    
    //Equals and hashCode fixed so Arsenal in different leagues is still the same team
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        TeamRecords other = (TeamRecords) obj;
        return teamName.equalsIgnoreCase(other.teamName);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(teamName.toLowerCase());
    }
    
    @Override
    public String toString() {
        return "TeamRecords{" +
                "teamName='" + teamName + '\'' +
                ", league='" + league + '\'' +
                ", matchesPlayed=" + matchesPlayed +
                ", winRate=" + winRate +
                ", sponsored=" + sponsored +
                ", foundedDate=" + foundedDate +
                ", lastMatchDateTime=" + lastMatchDateTime +
                '}';
    }
}
