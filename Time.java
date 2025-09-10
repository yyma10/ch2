public class Time {
    public static void main (String[] args){

        //Variable Declarations
        double hour = 12.0;
        double minute = 48.0;
        double second = 27.0;

        double hourmulti = 60 * 60;

        //Time Math
        double TimeSince = hour * hourmulti + minute * 60.0 + second;
        double TimeRemaining = 24*hourmulti - (hour * hourmulti + minute * 60 + second);
        double TimePercent = TimeSince / (24*hourmulti) * 100;
        double TimeElapsed = ((hour * hourmulti)+(minute * 60)+(second)) - ((12 * hourmulti) + (36 * 60) + (15));

        //Print Out
        System.out.println("Time Since Midnight: " + TimeSince);
        System.out.println("Time Remaining: " + TimeRemaining);
        System.out.println("Percentage of Day Gone: " + TimePercent + "%");
        System.out.println("Time Since Start: " + TimeElapsed);
    }
}
