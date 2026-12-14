public class MethodOverLoadingWithReturnType {
    public static void main(String[] args) {
        // JVM calls main method
        System.out.println(add(5, 2, 6));
        System.out.println(add( 5, 2));
        System.out.println(add("10", "12"));
    }
    // Below: I have developed three methods(add) with return type
    // --> with same names --> but variation in the arguments
    //Variation in datatype(means int, string),
    // variation in the length of the parameter(means below in first method: Three int's declared,
    // second method: Two int's variable declared
    // Third method: Two string variable declared
    public static int add(int num1, int num2, int num3 ) {
        return(num1+num2+num3);
    }

    public static int add(int num1, int num2 ) {
        return(num1+num2);
    }

    public static String add(String num1, String num2 ) {
        return(num1+num2);
    }
}
