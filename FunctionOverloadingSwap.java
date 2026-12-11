public class Q13_FunctionOverloadingSwap {
    static void swap(int a, int b) {
        System.out.println("Before swap (int): " + a + ", " + b);
        int temp = a; a = b; b = temp;
        System.out.println("After swap  (int): " + a + ", " + b);
    }

    static void swap(double a, double b) {
        System.out.println("Before swap (double): " + a + ", " + b);
        double temp = a; a = b; b = temp;
        System.out.println("After swap  (double): " + a + ", " + b);
    }

    static void swap(char a, char b) {
        System.out.println("Before swap (char): " + a + ", " + b);
        char temp = a; a = b; b = temp;
        System.out.println("After swap  (char): " + a + ", " + b);
    }

    public static void main(String[] args) {
        swap(10, 20);
        swap(2.5, 7.5);
        swap('A', 'B');
    }
}
