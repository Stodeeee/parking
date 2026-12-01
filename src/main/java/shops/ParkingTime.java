package shops;

import java.time.Duration;


public class ParkingTime {
    private final Duration duration;
    private static final int PAID_TIME = 15;

    public ParkingTime(Duration duration) {
        this.duration = duration;
    }
    private long days()    { return duration.toDaysPart(); }
    private long hours()   { return duration.toHoursPart(); }
    private long minutes() { return duration.toMinutesPart(); }
    private long seconds() { return duration.toSecondsPart(); }
    private long totalDays()    { return duration.toDays(); }
    private long totalMinutes() { return duration.toMinutes(); }

    public boolean isPaid() {
        ParkingTime d = new ParkingTime(this.duration);
        return d.totalMinutes() > PAID_TIME;}

    public long paidHours() {
        long l = this.hours();
        if (this.minutes() > 0 || this.seconds() > 0) {
           l += 1;
        }
        return l;
    }
    public long currentDayNumber() {return this.days() + 1;}
    public long fullDays() {return this.totalDays();}
}