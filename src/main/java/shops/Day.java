package shops;

import java.time.Duration;

public class Day {
    private final Duration duration;

    public Day(Duration duration) {
        this.duration = duration;
    }
    public long days()    { return duration.toDaysPart(); }
    public long hours()   { return duration.toHoursPart(); }
    public long minutes() { return duration.toMinutesPart(); }
    public long seconds() { return duration.toSecondsPart(); }

    public long totalDays()    { return duration.toDays(); }
    public long totalHours()   { return duration.toHours(); }
    public long totalMinutes() { return duration.toMinutes(); }
    public long totalSeconds() { return duration.getSeconds(); }
    public long totalMillis()  { return duration.toMillis(); }
}
