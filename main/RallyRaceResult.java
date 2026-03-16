package main;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private List<RaceEntry> entries = new ArrayList<>();

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        entries.add(new RaceEntry(position, driver, points));
        driver.addPoints(points);
        entries.sort(Comparator.comparingInt(RaceEntry::getPosition));
    }

    @Override
    public List<RaceEntry> getRaceEntries() {
        return new ArrayList<>(entries);
    }

    @Override
    public String getRaceDetails() {
        return raceName + " (" + location + ")";
    }
}