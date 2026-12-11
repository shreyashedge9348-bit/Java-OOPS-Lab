public class Q20_GenericFindMaximum {
    public static <T extends Comparable<T>> T findMaximum(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }

        T maximum = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(maximum) > 0) {
                maximum = array[i];
            }
        }
        return maximum;
    }

    public static void main(String[] args) {
        Integer[] integers = {10, 50, 20, 90, 30};
        Double[] decimals = {2.5, 9.8, 4.1, 7.6};
        String[] words = {"Java", "Python", "C", "JavaScript"};

        System.out.println("Maximum integer = " + findMaximum(integers));
        System.out.println("Maximum floating-point number = " + findMaximum(decimals));
        System.out.println("Maximum string (lexicographically) = " + findMaximum(words));
    }
}
