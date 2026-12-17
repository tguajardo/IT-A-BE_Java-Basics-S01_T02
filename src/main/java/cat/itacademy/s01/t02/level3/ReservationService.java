package cat.itacademy.s01.t02.level3;

import java.util.ArrayList;
import java.util.List;

public class ReservationService {

    private final int totalRows;
    private final int seatsPerRow;
    private List<Seat> seats;

    public ReservationService(int totalRows, int seatsPerRow) {
        if (totalRows < 1) {
            throw new InvalidSeatException("Rows must be at least 1");
        }
        if (seatsPerRow < 1) {
            throw new InvalidSeatException("Seats per Row must be at least 1");
        }
        this.totalRows = totalRows;
        this.seatsPerRow = seatsPerRow;
        this.seats = new ArrayList<>();
    }

    public List<Seat> getAllSeats() {
        return new ArrayList<>(seats);
    }

    public List<Seat> getSeatsByPerson(String name) {
        Seat.validateName(name);

        List<Seat> seatsByPerson = new ArrayList<>();

        for (Seat s : seats) {
            if (name.equals(s.getPersonName())) {
                seatsByPerson.add(s);
            }
        }

        return seatsByPerson;
    }

    private void validateSeatPosition(int row, int seat) {
        if (row < 1 || row > totalRows) {
            throw new InvalidSeatException("Invalid Row");
        }
        if (seat < 1 || seat > seatsPerRow) {
            throw new InvalidSeatException("Invalid Seat");
        }
    }

    private Seat findSeat(int row, int seat) {
        for (Seat s : seats) {
            if (s.getRow() == row && s.getSeat() == seat) {
                return s;
            }
        }
        return null;
    }

    public void reserveSeat(int row, int seat, String name) {
        validateSeatPosition(row, seat);

        if (findSeat(row, seat) != null) {
            throw new SeatAlreadyTakenException("The Seat is already reserved.");
        }

        seats.add(new Seat(row, seat, name));
    }

    public void cancelSeat(int row, int seat) {
        validateSeatPosition(row, seat);

        Seat seatToErase = findSeat(row, seat);
        if (seatToErase == null) {
            throw new SeatAlreadyEmptyException("The Seat is empty.");
        }

        seats.remove(seatToErase);
    }

    public void cancelAllByPerson(String name) {
        Seat.validateName(name);

        seats.removeIf(s -> name.equals(s.getPersonName()));
    }

}
