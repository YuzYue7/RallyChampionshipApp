package main;
import java.util.ArrayList;
import java.util.List;

public class ChampionshipManager {
    private static ChampionshipManager instance;
    private static int totalDrivers = 0;
    private static int totalRaces = 0;
    private List<Driver> drivers = new ArrayList<>();
    private List<RaceResult> raceResults = new ArrayList<>();

    private ChampionshipManager() {}

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void addDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    public void addRaceResult(RaceResult result) {
        raceResults.add(result);
        totalRaces++;
    }

    public List<Driver> getDrivers() {
        return new ArrayList<>(drivers);
    }

    public List<RaceResult> getRaceResults() {
        return new ArrayList<>(raceResults);
    }

    public List<Driver> getChampionshipStandings() {
        List<Driver> sorted = new ArrayList<>(drivers);
        sorted.sort((d1, d2) -> d2.getTotalPoints() - d1.getTotalPoints());
        return sorted;
    }

    public Driver getLeadingDriver() {
        if (drivers.isEmpty()) return null;
        return getChampionshipStandings().get(0);
    }

    public int calculateTotalChampionshipPoints() {
        return drivers.stream().mapToInt(Driver::getTotalPoints).sum();
    }

    public static int getTotalDrivers() {
        return totalDrivers;
    }

    public static int getTotalRaces() {
        return totalRaces;
    }
}