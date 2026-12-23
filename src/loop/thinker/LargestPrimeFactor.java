package loop.thinker;

public class LargestPrimeFactor {

    public static void main(String[] args) {
        System.out.println(getLargestPrime(45));
        System.out.println(getLargestPrime(7));
    }
    /**
     * The method should calculate the largest prime factor of a given number and return it.
     *      eg1: getLargestPrime (45) should return 5, since (3 * 3 * 5 = 45)
     *      eg2: getLargestPrime (21) should return 7, since (3 * 7 = 21)
     *      eg3: getLargestPrime (7); should return 7 since 7 is only prime number in it divisors
     */
    public static int getLargestPrime(int number) {

        if (number < 2) {
            return -1;
        }

        int factor = -1;
        for (int i = 2; (i*i) <= number; i++) {
            if (number % i == 0){
                factor = i;
                //keep dividing with same number
                while (number % i == 0) {
                    number /= i;
                }
            }
        }
        return number == 1 ? factor : number;
    }
}


/**
 * 1. Start a loop that iterates from 2 up to the square root of the input number. This is because the largest prime factor of a number cannot exceed its square root.
 * 2. Inside the loop, check if the current value of i is a factor of the input number. You can do this by checking if the remainder of number % i is zero. If it's not, move to the next iteration using continue.
 * 3. Factorization: If i is a factor of the number, store its value in the factor variable. Then, perform factorization to remove all instances of i from the number.
 * 4. Final Check: After the loop, if the number is equal to 1, it means the factorization has been completed successfully and the largest prime factor is stored in the factor variable. Return factor. If number is not 1, it means it is itself a prime number, so return number.
 */
