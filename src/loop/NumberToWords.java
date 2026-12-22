package loop;

public class NumberToWords {

    public static void main(String[] args) {
        numberToWords(1456780);
    }

    /**
     * The method prints out the input number in words for each digit.
     * @param number
     */
    public static void numberToWords(int number){
        if (number < 0) {
            System.out.println("Invalid Value");
            return;
        }
        // get reversed number
        int reverse = reverse(number);

        // subtract numberDigits and reverseDigits to get leading zeroes
        int leadingZeroes = getDigitCount(number) - getDigitCount(reverse);

        if (number == 0) {
            System.out.println("Zero");
            return;
        }

        while (reverse != 0) {
            int lastDigit = reverse % 10;
            switch (lastDigit) {
                case 0 -> System.out.println("Zero");
                case 1 -> System.out.println("One");
                case 2 -> System.out.println("Two");
                case 3 -> System.out.println("Three");
                case 4 -> System.out.println("Four");
                case 5 -> System.out.println("Five");
                case 6 -> System.out.println("Six");
                case 7 -> System.out.println("Seven");
                case 8 -> System.out.println("Eight");
                case 9 -> System.out.println("Nine");
            }
            reverse /= 10;
        }

        for (int i = 0; i < leadingZeroes; i++) {
            System.out.println("Zero");
        }
    }

    /**
     * helper method to reverse the number
     * @return reverse of input number
     */
    public static int reverse(int number) {
        int reverse = 0;
        while (number != 0) {
            // multiply by 10 then and add last digit (number % 10)
            reverse = reverse * 10 + number % 10;
            number /= 10; // discard last digit
        }
        return reverse;
    }


    /**
     * The method getDigitCount should have one int parameter called number and return the count of the digits in that number.
     * If the number is negative, return -1 to indicate an invalid value.
     * For example, if the number has a value of 100, the method getDigitCount should return 3 since the number 100 has 3 digits (1, 0, 0).
     */
    public static int getDigitCount(int number) {
        if (number < 0) {
            return -1;
        }

        if (number == 0) {
            return 1;
        }

        int count = 0;
        // start from 1 and multiply by 10 each step so i goes 1, 10, 100, 1000
        // count how many times it was multiplied, and that's the digit count
        for (int i = 1; i <= number; i *= 10) {
            count++;
        }

        return count;
    }

}