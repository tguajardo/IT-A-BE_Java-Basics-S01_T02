package cat.itacademy.s01.t02.level2;

public class Main {
    public static void main(String[] args) {
        System.out.println(ConsoleReader.readByte("Input a Byte: "));
        System.out.println(ConsoleReader.readInt("Input an Int: "));
        System.out.println(ConsoleReader.readDouble("Input a Double: "));
        System.out.println(ConsoleReader.readFloat("Input a Float: "));
        System.out.println();
        System.out.println(ConsoleReader.readChar("Input a Char: "));
        System.out.println(ConsoleReader.readString("Input a String: "));
        System.out.println(ConsoleReader.readYesNo("Input \"s\" or \"n\": "));
    }
}
