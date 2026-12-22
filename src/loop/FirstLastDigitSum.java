package loop;

public class FirstLastDigitSum {

    public static void main(String[] args) {
        int num = 47091748;
        String str = "Sum of first and last digit for [%d] = %d";
        System.out.printf(str, num, sumOfFirstAndLastDigit(num));
    }

    /**
     * Method takes a number as parameter and returns sum of first and last digit in that number
     * @param number
     * @return sum of first and last digit
     */
    public static int sumOfFirstAndLastDigit(int number){
        if(number<0) return -1;

        int last = number%10;
        int tempFirstNumber = number;

        while(tempFirstNumber >= 10){ //stops when only 1 digit remains, giving us first digit
            tempFirstNumber /= 10;
        }

        return last+tempFirstNumber;
    }
}


/**
 * 1. Get the Last Digit:
 *      Use the modulus operator (%) to get the last digit of the number. This is done by calculating number % 10.
 * 2. Get the First Digit:
 *      Create a while loop that continues as long as number is greater than or equal to 10. This is because we want to reduce the number to a single digit (the first digit).
 *      Inside the loop, divide number by 10 (number /= 10) to remove the last digit and keep reducing it until there's only one digit left.
 * 4. Calculate and Return the Sum:
 *      The value of number after the loop will be the first digit.
 *      Add the firstDigit and lastDigit together and return the result.
 */
