# S1.02 - Java Exceptions (Level 1)

A small sales application that practises exception handling in Java.

## What it does

- Stores products (`name`, `price`) in a sale.
- Calculates the total price of the sale.
- Throws a custom `EmptySaleException` if the sale has no products.
- Triggers and catches an `IndexOutOfBoundsException`.

## Classes

| Class | Responsibility |
| --- | --- |
| `Product` | A single product with a name and a price |
| `Sale` | Holds the products and calculates the total |
| `EmptySaleException` | Custom exception for an empty sale |
| `Main` | Demonstrates the three scenarios |

## Checked vs unchecked exceptions

- **Checked** (subclass of `Exception`, excluding `RuntimeException`): the compiler forces you to catch it or declare it with `throws`. Use it for failures the caller is expected to recover from.
- **Unchecked** (subclass of `RuntimeException`): the compiler does not force anything. It usually signals a programming error or a broken rule.

`EmptySaleException` started as checked and was then changed to unchecked, as the exercise asks. The existing `try/catch` blocks still work.

## Expected output

```text
Error: Per fer una venda primer has d’afegir productes
cat.itacademy.s01.t02.level1.EmptySaleException: Per fer una venda primer has d’afegir productes
Total sale: 1285.0 €
Index error: Index 10 out of bounds for length 3
java.lang.IndexOutOfBoundsException: Index 10 out of bounds for length 3
```
