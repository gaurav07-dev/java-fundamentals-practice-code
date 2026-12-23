package basic;

import java.util.Scanner;

public class ScannerDemo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int counter = 0;
        int num = 0;
        do {
            System.out.println("Enter a valid number #" + (counter+1));
            try{
               num  = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid Number. Try Again");
                continue;
            }
            sum += num;
            counter++;
        } while (counter<5);

        System.out.println("Your sum is: " + sum);

        //call inputThenPrintSumAndAverage
        inputThenPrintSumAndAverage();
    }

    public static void inputThenPrintSumAndAverage() {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int counter = 0;

        while(scanner.hasNextInt()){
            sum += scanner.nextInt();
            counter++;
        }
        scanner.close();

        int avg = counter == 0 ? 0 : (int) Math.round((double) sum/counter);
        System.out.print("SUM = " + sum + " AVG = " + avg);
    }
}
