package loop;

public class NumberPalindrome {
// +ve and -ve both are palindrome
    public static boolean isPalindrome(int number){
        int reverse = 0;
        int tempNum = number;

        while(tempNum!=0){
            reverse = (reverse*10) + (tempNum%10);
            tempNum /= 10;
        }

        return number==reverse;
    }
}