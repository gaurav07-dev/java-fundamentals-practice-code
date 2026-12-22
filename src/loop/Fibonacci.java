package loop;

public class Fibonacci {

    public static void main(String[] args) {
        printFibonacciSeries(1834);
    }

    /**
     * The Fibonacci series is a list of numbers starting with 0 and 1where every next number is the sum of the previous two.
     * e.g: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144….
     * @param number
     */
    private static void printFibonacciSeries(int number) {
        int a = 0;
        int b = 1;

        System.out.print(a + " " + b);

        while ((a+b) <= number) {
            System.out.print(" " + (a+b));
            b = a+b; //swapped without third variable
            a = b-a;
        }
    }
}
