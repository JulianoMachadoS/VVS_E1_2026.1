# beecrowd 1392 — Electricity Bill

Java solution for **beecrowd 1392 - Electricity Bill**.

Problem link:  
https://judge.beecrowd.com/en/problems/view/1392

## Problem

The problem provides two values:

- `A`: the total bill if the electricity consumption of two people were combined.
- `B`: the difference between their individual electricity bills.

Since the electricity tariff is progressive, the goal is to determine the **smaller individual bill**.

The tariff is calculated according to the following ranges:

| Consumption | Price per unit |
| --- | ---: |
| Up to 100 | 2 |
| 101 to 10,000 | 3 |
| 10,001 to 1,000,000 | 5 |
| Above 1,000,000 | 7 |

## Solution

The solution uses **two binary searches**.

### 1. Convert the total bill into total consumption

The `calcPrice` method calculates the bill for a given electricity consumption according to the progressive tariff system.

Since the input provides the total price instead of the total consumption, the `calcConsumption` method performs a binary search to determine the amount of electricity whose calculated price is equal to `A`.

After this step, the total combined consumption of both people is known.

### 2. Split the consumption

A second binary search is used to determine how the total consumption is divided between the two people.

For each possible division, the program calculates the price of both bills and compares their difference with `B`.

```java
long diff = calcPrice(mid)
        - calcPrice(totalKwh - mid);
```

If the calculated difference is equal to `B`, the correct distribution has been found.

Since `mid` represents the higher consumption, the smaller bill is calculated using:

```java
calcPrice(totalKwh - mid)
```

The program then prints the value of the **smaller bill**.

## Project Structure

The project follows the standard Maven directory structure:

```text
.
├── pom.xml
├── README.md
├── docs/
│   └── img/
│       ├── structure.png
│       └── tests.png
└── src/
    ├── main/
    │   └── java/
    │       └── Main.java
    └── test/
        └── java/
            └── CwaTests.java
```

### Project Structure

The following image shows the project organization:

![Project structure](docs/img/structure.png)

## Tests

The project uses **JUnit** to validate the solution.

The test simulates the standard input using `ByteArrayInputStream` and captures the standard output using `ByteArrayOutputStream`.

Example input:

```text
1100 300
35515 27615
0 0
```

Expected output:

```text
350
2900
```

The generated output is compared with the expected result using:

```java
assertEquals(expected, actual);
```

### Test Results

The automated test was executed using Maven and JUnit.

![Test results](docs/img/tests.png)

## Running the Tests

The project uses Maven.

To run the test suite, execute the following command from the project root:

```bash
mvn test
```

A successful execution should display:

```text
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

## Technologies

- Java 17
- Maven
- JUnit 6
- Maven Surefire Plugin

## Complexity

The solution performs two binary searches.

Since the bill calculation uses only four fixed tariff ranges, `calcPrice` runs in constant time.

Therefore, the overall time complexity is approximately:

```text
O(log C)
```

where `C` represents the electricity consumption search range.

The additional space complexity is:

```text
O(1)
```

## Reference

[beecrowd 1392 — Electricity Bill](https://judge.beecrowd.com/en/problems/view/1392)