package loop;

public class SumOfAllDigit {
    public static void main(String[] args) {
        System.out.print(getSumOfAllDigit(102345));
    }


    // returns sum of all digit in a number
    public static int getSumOfAllDigit(int number){
        if(number<0) return -1;

        int sum = 0;

        while(number>0){
            sum += number%10;
            number /= 10;
        }

        return sum;
    }
}
