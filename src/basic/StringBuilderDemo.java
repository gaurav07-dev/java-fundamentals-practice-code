package basic;

public class StringBuilderDemo {

    public static void main(String[] args) {
        //default capacity is 16, can hold 16 char, will automatically increase if more char needed
        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder stringBuilder32 = new StringBuilder(32);  //capacity 32
        StringBuilder stringBuilderObject = new StringBuilder("Hello" + " World");
        StringBuilder stringBuilderType = new StringBuilder(stringBuilderObject);

        printInfo(stringBuilder);
        printInfo(stringBuilder32);
        printInfo(stringBuilderObject);
        printInfo(stringBuilderType);


    }

    public static void printInfo(StringBuilder str){
        System.out.println(str);
        System.out.println("Length: " + str.length());
        System.out.println("Capacity: " + str.capacity());
        System.out.println("Appended 'TESTING' at end: " + str.append(" Open World !"));
        System.out.println("Replaced 8-9 index char with AK47: " + str.replace(8,10, "AK47"));
        System.out.println("Deleting 8-10th index char: " + str.delete(8,11));
        System.out.println("Inserting at index 11th: " + str.insert(11, '@'));
        System.out.println("DeletingCharAt 0th index and then adding $ at same place (method chaining) : "
                + str.deleteCharAt(0).insert(0, '$'));
        System.out.println("Reversed: " + str.reverse());

        str.setLength(70);
        System.out.println("Increasing length:  " + str);  //fills out extra space

        str.setLength(10);
        System.out.println("Decreasing length:  " + str);  // removes all other char more than mentioned length

        //many String methods are also usable here
        System.out.printf("%nSubstring from index 2 to 5: %s%n", str.substring(2,6));
        System.out.printf("First IndexOf char r: %d%n", str.indexOf("r"));
        System.out.printf("Last IndexOf char r: %d%n", str.lastIndexOf("r", 8));

        System.out.println("*".repeat(50));
    }
}