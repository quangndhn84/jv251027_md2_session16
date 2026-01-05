package method_reference;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        Student student1 = new Student("SV001", "Nguyễn Văn A", 22);
        Student student2 = new Student("SV002", "Nguyễn Văn B", 20);
        Student student3 = new Student("SV003", "Nguyễn Văn C", 21);
        List<Student> listStudents = new ArrayList<Student>();
        listStudents.add(student1);
        listStudents.add(student2);
        listStudents.add(student3);
        //In thông tin sinh viên sử dụng foreach
        System.out.println("THÔNG TIN SINH VIÊN SỬ DỤNG FOREACH:");
        for (Student student : listStudents) {
            System.out.println(student);
        }
        //In thông tin sinh viên sử dụng forach của collection
        System.out.println("THÔNG TIN SINH VIÊN SỬ DỤNG FOREACH CỦA COLLECTION + lambda");
        listStudents.forEach(student -> System.out.println(student));
        //In thông tin sinh viên sử dụng foreach + lambda + method reference
        System.out.println("THÔNG TIN SINH VIÊN VỚI FOREACH + Lambda + method_reference");
        listStudents.forEach(System.out::println);
    }
}
