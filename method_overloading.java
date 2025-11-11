public class method_overloading {
    public static int multiplication(int a, int b) {
        return a * b;
    }

    public static double multiplication(double a, double b) {
        return a * b;
    }


    public static int multiplication(int a, int b, int c) {
        return a * b * c;
    }

    public static void main(String[] args) {
        System.out.println(multiplication(2, 3));
        System.out.println(multiplication(2.5, 3.5));
        System.out.println(multiplication(2,3,4));
    }
}
