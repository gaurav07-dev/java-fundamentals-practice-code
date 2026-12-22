package loop;

public class ForDemo {

    public static void main(String[] args) {
        int sum = 0;

        for(int i=1, counter=0; i<=1000; i++){

            if(i%3==0 && i%5==0){
                System.out.print(i + " ");
                sum += i;
                counter++;
            }

            if(counter==5){
                break;
            }
        }
        System.out.println("\nSum: " +sum);
    }
}
