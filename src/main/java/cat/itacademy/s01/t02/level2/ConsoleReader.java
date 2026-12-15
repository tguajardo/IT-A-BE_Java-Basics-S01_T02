package cat.itacademy.s01.t02.level2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleReader {
    private static final Scanner SCANNER = new Scanner(System.in);


    //InputMismatchException
    public static byte readByte(String message) {
        while (true) {
            System.out.print(message);
            try {
                return SCANNER.nextByte();
            } catch (InputMismatchException e) {
                System.out.println("Format error. Try Again");

            } finally {
                SCANNER.nextLine();
            }
        }
    }

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return SCANNER.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Format error. Try Again");
            } finally {
                SCANNER.nextLine();
            }
        }
    }

    public static float readFloat(String message) {
        while (true) {
            System.out.print(message);
            try {
                return SCANNER.nextFloat();
            } catch (InputMismatchException e) {
                System.out.println("Format error. Try Again");
            } finally {
                SCANNER.nextLine();
            }
        }
    }

    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return SCANNER.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Format error. Try Again");
            } finally {
                SCANNER.nextLine();
            }
        }
    }

    //excepció personalitzada
    private static char validateChar(String input)
            throws InvalidInputException {

        if (input.length() != 1) {
            throw new InvalidInputException("Expected exactly one character");
        }

        return input.charAt(0);
    }

    public static char readChar(String message) {
        while (true) {
            try {
                System.out.print(message);
                String input = SCANNER.nextLine();

                return validateChar(input);
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static String validateString(String input)
            throws InvalidInputException {

        if (input.isEmpty()) {
            throw new InvalidInputException("Expected a String");
        }

        return input;
    }

    public static String readString(String message) {
        while (true) {
            try {
                System.out.print(message);
                String input = SCANNER.nextLine().trim();

                return validateString(input);
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static boolean validateYesNo(String input)
            throws InvalidInputException {
        if (!input.equals("s") && !input.equals("n")) {
            throw new InvalidInputException("Expected \"s\" or \"n\"");
        }

        return input.equals("s");
    }

    public static boolean readYesNo(String message) {
        while (true) {
            try {
                System.out.print(message);
                String input = SCANNER.nextLine().trim();

                return validateYesNo(input);
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
