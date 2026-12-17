package cat.itacademy.s01.t02.level3;


public class Main {
    public static void main(String[] args) {
        int rows = ConsoleUI.readPositiveInt("Number of Rows: ");
        int seatsPerRow = ConsoleUI.readPositiveInt("Number of Seats per Row: ");

        ReservationService service = new ReservationService(rows, seatsPerRow);

        ConsoleUI ui = new ConsoleUI(service);

        ui.start();
    }
}
