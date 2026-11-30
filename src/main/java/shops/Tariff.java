package shops;

public class Tariff {

    public static long calculationSum(Day days){
        long hours = days.hours();
        if (days.minutes() > 0 || days.seconds() > 0) {
            hours++;
        }
        long sum = 0;
        for (long h = 1; h <= hours; h++) {
            sum += hourPrice(h);
        }
        return Math.min(sum, dayPrice(days.days() + 1));
    }
    public static long tariffForDaily(Day days){
        long sum = 0;
        for(long d = 1; d <= days.totalDays(); d++){
            sum += dayPrice(d);
        }
        return sum;
    }

    public static long hourPrice(long h){
        return Math.max(100 - 5 * (h - 1), 50);
    }

    public static long dayPrice(long d){
        return Math.round(1200 * Math.pow(0.9, d - 1));
    }
}
