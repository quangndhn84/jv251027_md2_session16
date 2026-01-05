package default_static_method;

public class Demo2 implements IDemo{
    @Override
    public void inputData() {

    }

    @Override
    public void displayData() {

    }

    //Opt2: Kế thừa và ghi đè
    public void hello(String name) {
        System.out.println("Ghi đè phương thức hello của interface");
    }

}
