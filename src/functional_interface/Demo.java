package functional_interface;

public class Demo {
    public static void main(String[] args) {
        //Không sử dụng biểu thức lambda
        IFunctional if1 = new IFunctional() {
            @Override
            public int addNumbers(int firstNumber, int secondNumber) {
                return firstNumber + secondNumber;
            }
        };
        System.out.println("Tổng 2 số 5 và 10 là: " + if1.addNumbers(5, 10));
        //Sử dụng biểu thức lambda
        IFunctional if2 = (a, b) -> {
            return a + b;
        };
        System.out.println("Tổng 2 số 10 v 20 là: " + if2.addNumbers(10, 20));
        //Biểu thức lambda rút gọn khi khối lệnh chỉ gồm 1 câu lệnh
        IFunctional if3 = (a, b) -> a + b;
        System.out.println("Tổng 2 số 20 và 30 là: " + if3.addNumbers(20, 30));
    }
}
