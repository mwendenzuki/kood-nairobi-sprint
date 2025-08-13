package sprint;
import java.time.DayOfWeek;
import java.time.LocalDate;

public class DayChecker {

    public static String checkDayType(LocalDate date) {
        DayOfWeek dayOfWeek = date.getDayOfWeek();

        switch (dayOfWeek) {
            case MONDAY:
            case TUESDAY:
            case THURSDAY:
            case FRIDAY:
                return "Weekday";
            case WEDNESDAY:
                return "Hump Day!";
            case SATURDAY:
            case SUNDAY:
                return "Weekend";
            default:
                return "Invalid day"; 
        }
    }
}