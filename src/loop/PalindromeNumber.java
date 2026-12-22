package loop;

public class PalindromeNumber {

    public static void main(String[] args) {
        int number = 1253521;
        System.out.printf("Is [%d] palindrome: %b",number,isPalindrome(number));
    }

    /**
     * Palindrome number is a number that is same when reversed (eg 121, 45654)
     * This method verifies that given is palindrome or not. Applicable for both +ve and -ve numbers
     */
    public static boolean isPalindrome(int number){
        int reverse = 0;
        int tempNum = number;

        while(tempNum != 0){ // this will support both +ve and -ve
            reverse = (reverse*10) + (tempNum%10);
            tempNum /= 10;
        }

        return number==reverse;
    }
}

/**
 * Tip: Logic to reverse a number
 *
 * Declare and initialize another variable to store the reverse of a number, for example reverse = 0.
 *
 * Extract the last digit of the given number by performing the modulo division (remainder).
 * Store the last digit to some variable say lastDigit = num % 10.
 * Increase the place value of reverse by one.
 * To increase place value multiply the reverse variable by 10 e.g. reverse = reverse * 10.
 * Add lastDigit to reverse.
 * Since the last digit of the number is processed, remove the last digit of num. To remove the last digit divide number by 10.
 * Repeat steps until number is not equal to (or greater than) zero.
 */