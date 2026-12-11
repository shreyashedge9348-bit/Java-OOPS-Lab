public class Q05_Pattern {
    public static void main(String[] args) {
        int rows = 4; // Change the number of rows if required.

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
