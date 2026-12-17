# S1.02 - Java Exceptions

## Level 1 - Excepcions personalitzades i control d’errors

A small sales application that practises exception handling in Java.

### What it does

- Stores products (`name`, `price`) in a sale.
- Calculates the total price of the sale.
- Throws a custom `EmptySaleException` if the sale has no products.
- Triggers and catches an `IndexOutOfBoundsException`.

### Classes

| Class | Responsibility |
| --- | --- |
| `Product` | A single product with a name and a price |
| `Sale` | Holds the products and calculates the total |
| `EmptySaleException` | Custom exception for an empty sale |
| `Main` | Demonstrates the three scenarios |

### Checked vs unchecked exceptions

- **Checked** (subclass of `Exception`, excluding `RuntimeException`): the compiler forces you to catch it or declare it with `throws`. Use it for failures the caller is expected to recover from.
- **Unchecked** (subclass of `RuntimeException`): the compiler does not force anything. It usually signals a programming error or a broken rule.

`EmptySaleException` started as checked and was then changed to unchecked, as the exercise asks. The existing `try/catch` blocks still work.

### Expected output

```text
Error: Per fer una venda primer has d’afegir productes
cat.itacademy.s01.t02.level1.EmptySaleException: Per fer una venda primer has d’afegir productes
Total sale: 1285.0 €
Index error: Index 10 out of bounds for length 3
java.lang.IndexOutOfBoundsException: Index 10 out of bounds for length 3
```

### Log4j2

Added Logger capabilities for comparison

### Expected Outcome

```shell
Error: Per fer una venda primer has d’afegir productes
cat.itacademy.s01.t02.level1.EmptySaleException: Per fer una venda primer has d’afegir productes
12:31:02.309 WARN  [main] cat.itacademy.s01.t02.level1.Main - Error: Per fer una venda primer has d’afegir productes
Total sale: 1285.0 €
Index error: Index 10 out of bounds for length 3
java.lang.IndexOutOfBoundsException: Index 10 out of bounds for length 3
12:31:02.316 ERROR [main] cat.itacademy.s01.t02.level1.Main - Index error: Index 10 out of bounds for length 3
java.lang.IndexOutOfBoundsException: Index 10 out of bounds for length 3
    at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
    at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
    at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
    at java.base/java.util.Objects.checkIndex(Objects.java:385)
    at java.base/java.util.ArrayList.get(ArrayList.java:427)
    at cat.itacademy.s01.t02.level1.Main.main(Main.java:37)
```

## Level 2 - Lectura segura des del teclat

A small application that catches errors when inputing the user inputs info

### What it does

- Creates validation to read different types of inputs
- Uses standard exceptions and custom ones
- Automatic retry until valid input is entered

## Level 3 - Reserves en el cinema

A small menu-driven application that simulates a cinema seat reservation system.

### Requirements

- All user inputs must be validated.
- Reservation names cannot contain numbers.
- A seat cannot be reserved more than once.
- An unreserved seat cannot be cancelled.
- The system must be resilient to invalid inputs and should not crash.

### Expected Output

```text
Number of Rows: 20
Number of Seats per Row: 20

--- Cinema reservations ---
1. Show all reserved seats
2. Show seats by person
3. Reserve a seat
4. Cancel a reservation
5. Cancel all reservations of a person
6. Exit
Choose an option: 3
Row: 1
Seat: 1
Person name: Tomas
Seat reserved.

--- Cinema reservations ---
1. Show all reserved seats
2. Show seats by person
3. Reserve a seat
4. Cancel a reservation
5. Cancel all reservations of a person
6. Exit
Choose an option: 3
Row: Tomas
Format error. Enter a number.
Row: 1
Seat: 1
Person name: Tomas
Error: The Seat is already reserved.
```
