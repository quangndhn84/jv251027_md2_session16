package default_static_method;

public interface IDemo {
    //Trước Java 8 chỉ chứa hằng số và phương thức trừu tượng
    void inputData();

    void displayData();

    //Từ Java8 bổ sung các phương thức triển khai default và static
    default void hello(String name) {
        System.out.println("Hello " + name);
    }

    static int addNumber(int number1, int number2) {
        return number1 + number2;
    }
}
