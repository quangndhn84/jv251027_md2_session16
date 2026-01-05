package stream;

import method_reference.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {
        Student student1 = new Student("SV001", "Nguyễn Văn A", 22);
        Student student2 = new Student("SV002", "Nguyễn Văn B", 20);
        Student student3 = new Student("SV003", "Nguyễn Văn C", 21);
        Student student4 = new Student("SV004", "Nguyễn Văn G", 20);
        Student student5 = new Student("SV005", "Nguyễn Văn F", 20);
        Student student6 = new Student("SV006", "Nguyễn Văn D", 18);
        List<Student> listStudents = new ArrayList<Student>();
        listStudents.add(student1);
        listStudents.add(student2);
        listStudents.add(student3);
        listStudents.add(student4);
        listStudents.add(student5);
        listStudents.add(student6);
        //1. In ra thông tin các sinh viên có tuổi lớn hơn hoặc bằng 21
        System.out.println("Các sinh viên có tuổi lớn hơn hoặc bằng 21 là: ");
        listStudents.stream()//B1. Chuyển tử Collection sang stream
                .filter(student -> student.getAge() >= 21)//B2. Thao tác trung gian
                .forEach(System.out::println);//B3. Thao tác đầu cuối
        //2. In ra thông tin các sinh viên có tuổi từ 18 đến 20 tối đa 2 sv
        System.out.println("2 sinh viên có tuổi từ 18 đến 20 là:");
        listStudents.stream()
                .filter(student -> student.getAge() >= 18 && student.getAge() <= 20)
                .limit(2).forEach(System.out::println);
        //3. In thông tin sinh viên thứ 3 và thứ 4 trong listStudents
        System.out.println("Thông tin sinh viên 3,4 và 5 là:");
        listStudents.stream().skip(2).limit(3).forEach(System.out::println);
        //4. Nhân 2 giá trị tuổi cua sinh viên
        System.out.println("Nhân 2 giá trị tuổi của sinh viên:");
        listStudents.stream().map(student -> student.getAge() * 2).forEach(System.out::println);
        //5. Sắp xếp sinh viên theo tuổi tăng dần
        System.out.println("Sắp xếp sinh viên theo tuổi tăng dần");
        listStudents.stream()
                .sorted(Comparator.comparing(Student::getAge))
                .forEach(System.out::println);
        //6. Sắp xêp sinh viên theo tuổi giảm dần
        System.out.println("Sắp xếp sinh viên theo tuổi giảm dần");
        listStudents.stream()
                .sorted(Comparator.comparing(Student::getAge).reversed())
                .forEach(System.out::println);
        //7. Sắp xếp theo tuổi giảm dần, bằng tuổi thì sắp xếp tiếp theo tên tăng dần
        System.out.println("Kết quả sắp xếp:");
        listStudents.stream()
                .sorted(Comparator.comparing(Student::getAge).reversed().thenComparing(Student::getStudentName))
                .forEach(System.out::println);
        //8. Tạo danh sách sinh viên gồm những sinh viên có tuổi lớn hơn 21 của listStudents
        List<Student> listChild = listStudents.stream().filter(student -> student.getAge() > 21)
//                                                            .collect(Collectors.toList());
                .toList();
        //9. Kiểm tra trong listStudents có sinh viên nào 20 tuổi không
        System.out.println("Kết quả 1: " + listStudents.stream().anyMatch(student -> student.getAge() == 20));
        //10. Xem tất cả sinh viên đều có tuổi lớn hơn 18 không
        System.out.println("Kết quả 2: " + listStudents.stream().allMatch(student -> student.getAge() > 18));
        //11. Xem tất cả sinh viên có tuổi khác 19 không
        System.out.println("Kết quả 3: " + listStudents.stream().noneMatch(student -> student.getAge() == 19));
        //12. In ra số lượng sinh viên có tuổi lớn hơn 19
        long cntStudent = listStudents.stream().filter(student -> student.getAge() > 19).count();
        System.out.println("Số sinh viên có tuổi lớn hơn 19 là: " + cntStudent);
    }
}
