package loop.thinker;

public class FlourPacker {


    /**
     * The parameter bigCount represents the count of big flour bags (5 kilos each).
     * The parameter smallCount represents the count of small flour bags (1 kilo each).
     * The parameter goal represents the goal amount of kilos of flour needed to assemble a package.
     *
     * Therefore, the sum of the kilos of bigCount and smallCount must be at least equal to the value of goal.
     * The method should return true if it is possible to make a package with goal kilos of flour.
     */
    public static boolean canPack(int bigCount, int smallCount, int goal) {

        if (bigCount < 0 || smallCount < 0 || goal < 0) {
            return false;
        }

        final int BIG_WEIGHT = 5;
        boolean result = false;
        int totalBigWeight = bigCount * BIG_WEIGHT;

        if (totalBigWeight >= goal) {
            int remaining = goal % BIG_WEIGHT;
            if (smallCount >= remaining) {
                result = true;
            }
        } else {
            if (smallCount >= goal - totalBigWeight) {
                result = true;
            }
        }

        return result;
    }
}


/**
 * 1. Calculate the total weight of the big flour bags by multiplying bigCount with the BIG_WEIGHT constant.
 * 2. Compare the totalBigWeight with the goal. If totalBigWeight >= goal, it means you have enough big flour bags to potentially reach the goal.
 * 3. If totalBigWeight >= goal, calculate the remaining weight needed to reach the goal by finding the remainder of goal divided by BIG_WEIGHT.
 *          Check if you have enough small flour bags (smallCount) to cover the remaining weight calculated in the previous step.
 *          If smallCount is greater than or equal to the remaining weight, it means you can pack the bags to reach the goal.
 * 4. Checking the Other Case: If totalBigWeight is less than the goal, you'll need to consider using both big and small flour bags.
 *          Calculate the weight that can be fulfilled using big flour bags (goal - totalBigWeight). Then check if you have enough small flour bags (smallCount) to cover the remaining weight.
 * 5. Return the Result: Based on the above conditions, set the result variable to true if packing is possible, and return it at the end of the method.
 */