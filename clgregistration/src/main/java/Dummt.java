import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Dummt {
	public static void main(String[] args) {
		LocalDate date1=LocalDate.now();
		LocalDate date2=LocalDate.of(2025,05,22);
		long val=ChronoUnit.DAYS.between(date2, date1);
		System.out.println(val);
	}

}
