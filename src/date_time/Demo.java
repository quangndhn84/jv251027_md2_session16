package date_time;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Demo {
    public static void main(String[] args) {
        //1. Lấy ngày hiện tại
        LocalDate dateNow = LocalDate.now();
        System.out.println("Ngày hiện tại: " + dateNow);
        //2. Lấy giờ hiện tại
        LocalTime timeNow = LocalTime.now();
        System.out.println("Giờ hiện tại: " + timeNow);
        //3. Lấy ngày giờ hiện tại
        LocalDateTime dateTimeNow = LocalDateTime.now();
        System.out.println("Ngày giờ hiện tại: " + dateTimeNow);
        //4. Tạo ngày sinh của bạn
        LocalDate birthDate = LocalDate.of(1984, 04, 23);
        System.out.println("Ngày sinh của bạn: " + birthDate);
        System.out.println("Năm hiện tại: " + dateNow.getYear());
        System.out.println("Tháng hiện tại: " + dateNow.getMonthValue());
        System.out.println("Thứ hiện tại: " + dateNow.getDayOfWeek());
        System.out.println("Sau 27 ngày nữa: " + dateNow.plusDays(27));
        //Định dạng dữ liệu
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Ngày sinh: " + birthDate.format(dtf));
    }
}
