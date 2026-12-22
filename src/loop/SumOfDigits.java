package loop;

public class SumOfDigits {

    public static void main(String[] args) {
        int num = 47091748;
        System.out.printf("Sum of ALL EVEN DIGITS for [%d] = %d %n", num, getEvenDigitSum(num));
        System.out.printf("Sum of ALL DIGITS for [%d] = %d", num, getSumOfAllDigit(num));
    }

    /**
     * Method takes a number as parameter and returns sum of all digits in that number
     * @param number
     * @return sum of all digits
     */
    public static int getSumOfAllDigit(int number){
        if(number<0) return -1;

        int sum = 0;

        while(number>0){
            sum += number%10;
            number /= 10;
        }

        return sum;
    }


    /**
     * Method takes a number as parameter and returns sum of all even digits found in that number
     * @param number
     * @return sum of all even digit
     */
    public static int getEvenDigitSum(int number) {
        if (number < 0) {
            return -1;
        }

        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            if (digit % 2 == 0) {
                sum += digit;
            }
            number /= 10;
        }

        return sum;
    }
}
