package sprint;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.EnumSet;
import java.util.Set;

public class WeekendCalculator {
    public long countWeekendDays (LocalDate startDate, LocalDate endDate){
		Set<DayOfWeek> weekendDays = EnumSet.of(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY);
		long weekendCount = 0;
		LocalDate currentDate = startDate;

		while (!currentDate.isAfter(endDate)) {
			if (weekendDays.contains(currentDate.getDayOfWeek())) {
				weekendCount++;
			}
			currentDate = currentDate.plusDays(1);
		}

		return weekendCount;
	}
}
