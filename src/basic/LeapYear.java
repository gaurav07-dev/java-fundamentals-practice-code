package basic;

public class LeapYear {

    public static void main(String[] args) {
        System.out.print(isLeapYear(2008));
    }

    public static boolean isLeapYear(int year){
        if(year < 1 || year > 9999) return false;

        boolean isIt = false;

        if (year%4 == 0) {
            if (year%100 == 0) {
                if(year%400 ==0){
                    isIt = true;
                }
            } else {
                isIt = true;
            }
        }

        return isIt;
    }

}