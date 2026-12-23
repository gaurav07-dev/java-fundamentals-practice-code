package basic;

public class DemoClass {

    public static void main(String[] args) {
        double doubleVar = 20.00d;
        double secondDoubleVar = 80.00d;
        double doubleSum = 100.00d * (doubleVar + secondDoubleVar);

        System.out.println("doubleSum: " + doubleSum);

        double remainder = doubleSum % 40.00d;
        System.out.println("Remainder : " + remainder);

        boolean booleanVal = !(remainder == 0.00d) ? true : false;

        System.out.println("Boolean: " + booleanVal);

        if (!booleanVal) {
            System.out.println("Got some remainder");
        }
    }
}


