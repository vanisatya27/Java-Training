public class ConstructorDemo {

    String name; //Global value

    // "ConstructorDemo" is non-static method
    public ConstructorDemo(String name) {
        //There are two variables with same names "name"
        this.name = name; // "this" is used to indicate the global variable.
    }
    //Below is the main method
    public static void main(String[] args) {
        ConstructorDemo obj = new ConstructorDemo("Vaani");
        System.out.println(obj.name);
    }
}