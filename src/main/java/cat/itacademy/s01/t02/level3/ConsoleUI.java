package cat.itacademy.s01.t02.level3;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private static final Scanner scanner = new Scanner(System.in);

    private final ReservationService service;

    public ConsoleUI(ReservationService service) {
        this.service = service;
    }

    public static int readPositiveInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                int number = Integer.parseInt(input);
                if (number < 1) {
                    System.out.println("Number should be a positive integer.");
                    continue;
                }
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Format error. Enter a number.");
            }
        }
    }

    private static String readName() {
        while (true) {
            System.out.print("Person name: ");
            String name = scanner.nextLine();
            try {
                Seat.validateName(name);
                return name.trim();
            } catch (InvalidPersonNameException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            int option = readPositiveInt("Choose an option: ");
            switch (option) {
                case 1 -> showAllSeats();
                case 2 -> showAllSeatsByPerson();
                case 3 -> reserveSeat();
                case 4 -> cancelSeat();
                case 5 -> cancelAllSeatsByPerson();
                case 6 -> {
                    System.out.println("Exiting. Good bye.");
                    running = false;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    public void printMenu() {
        System.out.println("\n--- Cinema reservations ---");
        System.out.println("1. Show all reserved seats");
        System.out.println("2. Show seats by person");
        System.out.println("3. Reserve a seat");
        System.out.println("4. Cancel a reservation");
        System.out.println("5. Cancel all reservations of a person");
        System.out.println("6. Exit");
    }

    public void showAllSeats() {
        printSeats(service.getAllSeats());
    }

    public void showAllSeatsByPerson() {
        String name = readName();
        printSeats(service.getSeatsByPerson(name));
    }

    public void reserveSeat() {
        int row = readPositiveInt("Row: ");
        int seat = readPositiveInt("Seat: ");
        String name = readName();

        try {
            service.reserveSeat(row, seat, name);
            System.out.println("Seat reserved.");
        } catch (InvalidSeatException | SeatAlreadyTakenException | InvalidPersonNameException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void cancelSeat() {
        int row = readPositiveInt("Row: ");
        int seat = readPositiveInt("Seat: ");

        try {
            service.cancelSeat(row, seat);
            System.out.println("Reservation cancelled.");
        } catch (InvalidSeatException | SeatAlreadyEmptyException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void cancelAllSeatsByPerson() {
        String name = readName();

        service.cancelAllByPerson(name);
        System.out.println("Reservations of " + name + " cancelled");
    }

    private void printSeats(List<Seat> seats) {
        if (seats.isEmpty()) {
            System.out.println("No seats found.");
            return;
        }
        for (Seat s : seats) {
            System.out.println(s);
        }
    }
}
