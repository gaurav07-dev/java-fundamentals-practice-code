package loop;

public class GreatestCommonDivisor {

    public static void main(String[] args) {
        System.out.println(getGreatestCommonDivisor(12,30));
    }

    /**
     * The method should return the greatest common divisor of the two numbers (int).
     * The greatest common divisor is the largest positive integer that can fully divide each of the integers.
     *
     * For example 12 and 30:
     *      12 can be divided by 1, 2, 3, 4, 6, 12
     *      30 can be divided by 1, 2, 3, 5, 6, 10, 15, 30
     * The greatest common divisor is 6 since both 12 and 30 can be divided by 6, and there is no resulting remainder.
     * @param first
     * @param second
     * @return greatest common divisor
     */
    public static int getGreatestCommonDivisor(int first, int second){
        if(first<10 || second<10) return -1;

        int commonMaxDivisor = 1;

        for(int i=2; i <= Math.min(second, first); i++){
            if(first%i == 0 && second%i==0){
                commonMaxDivisor = i;
            }
        }

        return commonMaxDivisor;

    }
}