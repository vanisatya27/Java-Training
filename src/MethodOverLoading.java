public class MethodOverLoading {
    public static void main(String[] args) {
        // JVM calls main method
        add(5,2, 6);
        add( 5,2);
        add("10", "12");
    }
  // Below: I have developed three methods(add) with no return type
  // --> with same names --> but variation in the arguments
  //Variation in datatype(means int, string),
  // variation in the length of the parameter(means below in first method: Three int's declared,
  // second method: Two int's variable declared
  // Third method: Two string variable declared
    public static void add(int a, int b, int c ) {
        System.out.println(a+b+c);
    }

    public static void add(int a, int b ) {
        System.out.println(a+b);
    }

    public static void add(String a, String b ) {
        System.out.println(a+b);
    }
}
