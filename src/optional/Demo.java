package optional;

import javax.swing.text.html.Option;
import java.util.Optional;

public class Demo {
    public static void main(String[] args) {
        String name = null;
        if (name != null) {
            System.out.println("In hoa tên: " + name.toUpperCase());
        } else {
            System.out.println("Tên đang bị null");
        }
        //Khởi tạo optional
        //1. Optional chứa giá trị
        Optional<String> optName = Optional.of("Nguyễn Duy Quang");
        //2. Optional có thể chứa giá trị null
        Optional<String> optNull = Optional.ofNullable(null);
        //3. Optional empty
        Optional<String> optEmpty = Optional.empty();
        if (optName.isPresent()) {
            System.out.println("Tên là: "+optName.get());
        }
        optName.ifPresent(System.out::println);
        optName.ifPresentOrElse(data -> {
            System.out.println(data);
        }, ()->{
            System.out.println("optName không có giá trị");
        });
    }
}
