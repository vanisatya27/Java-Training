public class demo {
    public static void main() {
        System.out.println("hello java");
        add();
        demo obj = new demo();
        obj.Subtract();
        obj.Multiply();
    }
    public static void add() {
        System.out.println("This is a add method");
    }
    public void Subtract() {
        System.out.println("This is a Subtract method");
    }
    public void Multiply() {
        System.out.println("This is a multiply method");
    }
}
