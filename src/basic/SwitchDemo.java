package basic;

public class SwitchDemo {

    public static void main(String[] args) {
        char c = 'X';

        System.out.println(natoChar(c));

    }

    public static String natoChar(final char c) {
        return switch (c) {
            case 'A' -> "Able";
            case 'B', 'X' -> "Baker";
            case 'C' -> "Charlie";
            case 'D' -> "Dog";
            default -> {
                System.out.println("heheheh");
                yield "bad bad bad: " + c;
            }
        };
    }
}
