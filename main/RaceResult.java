package main;
import java.util.List;

public interface RaceResult {
    class RaceEntry {
        private final int position;
        private final Driver driver;
        private final int points;

        public RaceEntry(int position, Driver driver, int points) {
            this.position = position;
            this.driver = driver;
            this.points = points;
        }

        public int getPosition() { return position; }
        public Driver getDriver() { return driver; }
        public int getPoints() { return points; }
    }

    void recordResult(Driver driver, int position, int points);
    List<RaceEntry> getRaceEntries();
    String getRaceDetails();
}