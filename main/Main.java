package main;

public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelCar = new GravelCar("Toyota", "Yaris", 300);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20", 320);

        Driver driver1 = new Driver("Sébastien Ogier", "France", gravelCar);
        Driver driver2 = new Driver("Kalle Rovanperä", "Finland", asphaltCar);
        Driver driver3 = new Driver("Ott Tänak", "Estonia", gravelCar);
        Driver driver4 = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.addDriver(driver1);
        manager.addDriver(driver2);
        manager.addDriver(driver3);
        manager.addDriver(driver4);

        RaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        race1.recordResult(driver1, 1, 25);
        race1.recordResult(driver3, 2, 18);
        race1.recordResult(driver2, 3, 15);
        race1.recordResult(driver4, 4, 12);
        manager.addRaceResult(race1);

        driver1.setCar(new AsphaltCar("Toyota", "Yaris", 310));

        RaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(driver2, 1, 25);
        race2.recordResult(driver4, 2, 18);
        race2.recordResult(driver1, 3, 15);
        race2.recordResult(driver3, 4, 12);
        manager.addRaceResult(race2);

        System.out.println("Championship Standings:");
        manager.getChampionshipStandings().forEach(driver ->
                System.out.printf("%d. %s (%s): %d points%n",
                        manager.getChampionshipStandings().indexOf(driver) + 1,
                        driver.getName(), driver.getCountry(), driver.getTotalPoints()));

        System.out.println("===== CHAMPIONSHIP LEADER =====");
        System.out.printf("%s with %d points%n",
                manager.getLeadingDriver().getName(), manager.getLeadingDriver().getTotalPoints());

        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipManager.getTotalRaces());
        System.out.printf("Average Points Per Driver: %.2f%n", ChampionshipStatistics.calculateAveragePoints());
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry());
        System.out.println("Total Championship Points: " + manager.calculateTotalChampionshipPoints());

        System.out.println("===== RACE RESULTS =====");
        manager.getRaceResults().forEach(race -> {
            System.out.println("Race: " + ((RallyRaceResult) race).getRaceDetails());
            ((RallyRaceResult) race).getRaceEntries().forEach(entry ->
                    System.out.printf("Position %d: %s - %d points%n",
                            entry.getPosition(), entry.getDriver().getName(), entry.getPoints()));
        });

        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}