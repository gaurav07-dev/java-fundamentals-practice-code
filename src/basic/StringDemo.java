package basic;

import java.util.Arrays;

public class StringDemo {
    public static void main(String[] args) {
        String str = "Bye, World! It's a fine day. Have a nice day.";

        /**
         * Static Factory Methods  => String.format and String.join are being used here
         */

        //################# STRING INSPECTION METHOD ###################
        int length = str.length();
        char firstCharacter = str.charAt(0);
        char lastCharacter = str.charAt(length - 1);
        int indexOfChar = str.indexOf("a");
        int lastIndexOfChar = str.lastIndexOf('a');
        int indexOfCharSequence = str.indexOf("day");
        int lastIndexOfCharSequence = str.lastIndexOf("day");
        int indexOfCharWithStartingIndex = str.indexOf("a", 20);  // starts checking from index 20 left to right
        int lastIndexOfCharStartingIndex = str.lastIndexOf('a', 40); // starts checking from index 40 right to left

        System.out.printf("Length: %d%n", length);  // printf() AND used %n for newline

        String formattedString = "Character at first position: %c".formatted(firstCharacter); //formatted()   AND used %c for char
        System.out.println(formattedString);

        String formatString = String.format("Last character: %c", lastCharacter);  //String.format()
        System.out.println(formatString);

        if("   ".isBlank()) System.out.println("It's blank, meaning either length is zero or only has whitespace");
        if(!"   ".isEmpty()) System.out.println("It's not empty, meaning length is more than 0 that includes whitespace");

        String textBlock = """
                
                Character index of 'a' is {%d}
                                Last index is {%d}
                String index of 'day' is {%d}
                                Last index is {%d}
                
                Index Search result from index 20 for 'a' is [%d]
                Last Index Search result from index 40 (in reverse) for 'a' is [%d]
                
                """
                .formatted(indexOfChar, lastIndexOfChar, indexOfCharSequence, lastIndexOfCharSequence, indexOfCharWithStartingIndex, lastIndexOfCharStartingIndex);
        System.out.println(textBlock);




        //####################### STRING COMPARISON METHODS ###########################
        /**
         * equals(), equalsIgnoreCase(), contains(), endsWith(), startsWith()
         */
        if("Hello World".equalsIgnoreCase("hello world")) System.out.println("Meaning both are having SAME content (case-insensitive check)");
        if(!"Hello World".equals("hello world")) System.out.println("Meaning both are NOT having same content (case-sensitive check)\n");
        if("Hello World".startsWith("Hello")) System.out.println("STARTS with 'Hello'"); // case-sensitive
        if("Hello World".endsWith("World")) System.out.println("END with 'World'"); // case-sensitive
        if("Hello World".contains("W")) System.out.println("CONTAINS 'W'"); // case-sensitive




        //#################### STRING MANIPULATION METHODS #########################
        /**
         * toUpperCase(), toLowerCase()
         * indent(), strip(), trim(), stripLeading(), stripTrailing(), stripIndent()
         * concat(), join(), repeat(), replace(), substring(), replaceAll(), replaceFirst()
         */
        System.out.println("UpperCase: " + str.toUpperCase());
        System.out.println("LowerCase: " + str.toLowerCase());

        System.out.println("\n\t strip() supports larger set of whitespace character than trim  \n\t".strip());
        System.out.println("\n\t stripLeading() would remove tab and newline from the beginning  \n\t".stripLeading());
        System.out.println("\n\t stripTrailing() would remove tab and newline from the end  \n\t".stripTrailing());
        System.out.println("\n\t trim() removes leading and trailing whitespace  \n\t".trim());

        System.out.println("\n\t stripIndent() only removes indentation  \n\t".stripIndent());

        String concattedString = "hello".concat(" My name is ").concat("Gaurav.").concat(" And this is method chaining");
        String joinString = String.join("/", "10","12", "1999");

        System.out.println(concattedString);
        System.out.println("Used String.join(deliminter_to_be_joined, elements) [String.join(\"/\", \"10\",\"12\", \"1999\")] : " + joinString);
        System.out.println("Substring with startingIndex (included):   " + str.substring(28));
        System.out.println("Substring with starting (included) and ending (non-included) index:   " + str.substring(28, 35));
        System.out.println("Replace takes char or string. Replaces all occurrences:   " + str.replace('a', '@'));
        System.out.println("Replace takes char or string. Replaces all occurrences:   " + str.replace("day", "@123"));
        System.out.println("ReplaceAll takes regex and replace all occurrences:   " + str.replaceAll("[A-Z]","@*"));
        System.out.println("ReplaceFirst takes regex and only replaces first occurrence):   " + str.replaceFirst("World", "@00"));
        System.out.println("Repeats string given number of times:   " + "*".repeat(20));
        System.out.println("Can add positive or negative parameter to add or remove indentation for that many character space".indent(20));


        char[] stringToCharArray = "Apple, Guava, Pineapple, Orange".toCharArray();
        System.out.println(Arrays.toString(stringToCharArray));
    }
}
