package main;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChampionshipStatistics {
    public static double calculateAveragePoints() {
        ChampionshipManager manager = ChampionshipManager.getInstance();
        int totalPoints = manager.calculateTotalChampionshipPoints();
        int totalDrivers = ChampionshipManager.getTotalDrivers();
        return totalDrivers == 0 ? 0.0 : (double) totalPoints / totalDrivers;
    }

    public static String findMostSuccessfulCountry() {
        ChampionshipManager manager = ChampionshipManager.getInstance();
        List<Driver> drivers = manager.getDrivers();
        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver driver : drivers) {
            String country = driver.getCountry();
            countryPoints.put(country, countryPoints.getOrDefault(country, 0) + driver.getTotalPoints());
        }

        return countryPoints.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No countries");
    }

    public static int countTotalRaces() {
        return ChampionshipManager.getTotalRaces();
    }
}