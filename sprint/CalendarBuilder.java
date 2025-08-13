package sprint;

import java.time.LocalDate;
import java.time.Month;

public class CalendarBuilder {
    public static String buildCalendar(String monthName, int year) {
        Month month = Month.valueOf(monthName.toUpperCase());
        LocalDate firstDay = LocalDate.of(year, month, 1);

        StringBuilder sb = new StringBuilder();
        sb.append(monthName.toUpperCase()).append(" ").append(year).append("\n");
        sb.append("Mon Tue Wed Thu Fri Sat Sun").append("\n");

        int firstDayOfWeek = firstDay.getDayOfWeek().getValue();
        int daysInMonth = month.length(firstDay.isLeapYear());

        for (int i = 1; i < firstDayOfWeek; i++) {
            sb.append("    ");
        }

        for (int day = 1; day <= daysInMonth; day++) {
            if (day < 10) {
                sb.append("  ").append(day); // two leading spaces
            } else {
                sb.append(" ").append(day); // one leading space
            }

            if ((firstDayOfWeek + day - 1) % 7 == 0 || day == daysInMonth) {
                sb.append("\n");
            } else {
                sb.append(" ");
            }
        }

        return sb.toString().stripTrailing();
    }

    public static void main(String[] args) {
        System.out.println(buildCalendar("November", 1996));
    }
}
