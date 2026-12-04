package shops;

import java.time.Duration;
import static shops.ParkingRules.PAID_TIME;

public class ParkingTime {
    private final Duration duration;

    public ParkingTime(Duration duration) {
        if(duration.isNegative()) {
            throw new IllegalArgumentException("Duration cannot be negative");
        }
        this.duration = duration;
    }
    private long days()    { return duration.toDaysPart(); }
    private long hours()   { return duration.toHoursPart(); }
    private long minutes() { return duration.toMinutesPart(); }
    private long seconds() { return duration.toSecondsPart(); }
    private long totalDays()    { return duration.toDays(); }
    private long totalMinutes() { return duration.toMinutes(); }

    public boolean isPaid() {
        ParkingTime timeParking = this;
        return timeParking.totalMinutes() > PAID_TIME;}

    public long paidHours() {
        long hours = this.hours();
        if (this.minutes() > 0 || this.seconds() > 0) {
            hours += 1;
        }
        return hours;
    }

    public long currentDayNumber() {return this.days() + 1;}
    public long fullDays() {return this.totalDays();}
}