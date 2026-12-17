package cat.itacademy.s01.t02.level3;

import java.util.Objects;

public class Seat {
    private int row;
    private int seat;
    private String personName;

    public Seat(int row, int seat, String personName) {
        this.row = row;
        this.seat = seat;
        setPersonName(personName);
    }

    protected static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidPersonNameException("Name can't be empty");
        }
        if (name.matches(".*\\d.*")) {
            throw new InvalidPersonNameException("Name can't have numbers in it");
        }
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        validateName(personName);
        this.personName = personName;
    }

    public int getSeat() {
        return seat;
    }

    public void setSeat(int seat) {
        this.seat = seat;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Seat seat1 = (Seat) o;
        return getRow() == seat1.getRow() && getSeat() == seat1.getSeat();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getRow(), getSeat());
    }

    @Override
    public String toString() {
        return "Seat[row:" + row + ", seat:" + seat + "] -> Reserved by " + personName;
    }
}
