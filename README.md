**Java Fundamentals: Control Structures Practice**

A collection of 26 small Java programs I wrote while learning the fundamentals of the language: input/output, conditionals, loops, `switch`, arrays and basic algorithms.
Each exercise lives in its own class inside the `EstructurasControl` package and can be run on its own.
Topics covered
Topic	Exercises
Output and variables	1
`while`, `for` and `do while` loops	2, 3, 4, 6, 23, 26
`if / else if / else`	5, 13, 14, 15, 18
`switch`	7, 16, 19
Reading user input with `Scanner`	6, 7, 8, 10, 13 to 20, 22, 23, 26
Input validation	6, 8, 15, 16
Arrays	9, 10, 11, 12, 17
Two-dimensional arrays	21
Strings and characters	10, 20, 23, 26
Nested loops and patterns	21, 24, 25
Math and algorithms (modulo, primes, digits)	4, 8, 13, 14, 15, 18, 19, 22
How to run
Eclipse
Import or copy the `EstructurasControl` package into a Java project.
Right-click any class, then Run As > Java Application.
When a program asks for input, click in the Console tab and type there.
Command line (JDK 17 or newer)
```bash
javac -d out src/EstructurasControl/*.java
java -cp out EstructurasControl.Ejercicio8
```
Exercises
1. Hello World
Prints a message to the console with `System.out.println`. It checks that the project, the JDK and the console are set up correctly.
2. Numbers from 1 to 100 with `while`
Prints every number from 1 to 100 using a `while` loop and a counter that increases on each pass.
Key idea: forgetting to increase the counter creates an infinite loop.
3. Numbers from 1 to 100 with `for`
The same program as exercise 2, written with a `for` loop to compare both structures.
4. Numbers from 1 to 100 divisible by 2 or 3
Loops through 1 to 100 and prints only the numbers divisible by 2 or by 3.
Key idea: the divisibility check goes inside an `if` (`number % 2 == 0 || number % 3 == 0`), not in the loop condition.
5. Comparing two numbers
Compares two numeric variables and says which one is greater, or if they are equal.
Key idea: `if / else if / else` with `>` and `==`.
6. Non-negative number validation
Asks for a number and keeps asking until it is 0 or greater, then prints it.
Key idea: `do while` runs at least once, which fits input validation.
7. Workday or weekend
Asks for a day of the week and says whether it is a workday.
Key idea: `switch` with stacked `case` labels, and `toLowerCase()` to ignore capitalization.
8. Number of digits
Asks for a positive integer, validates it and prints how many digits it has (for example, 1250 has 4 digits).
Key idea: divide by 10 until reaching 0, counting the divisions. Handles singular and plural ("1 digit", "4 digits") and rejects non-numeric input with `hasNextInt()`.
9. Sum and average of 1 to 100
Fills an array of 100 positions with the numbers 1 to 100 and prints their sum (5050) and average (50.5).
Key idea: divide by `100.0` so the average keeps its decimals.
10. Sentence to character array
Reads a sentence and stores its characters in a `char` array, then prints each position.
Key idea: `toCharArray()`, or copying with `charAt(i)`.
11. Reversed array
Copies `{1, 2, 3, 4, 5}` into a second array in reverse order: `{5, 4, 3, 2, 1}`.
Key idea: `inverted[i] = original[original.length - 1 - i]`.
12. Sorted array
Sorts `{5, 6, 2, 10, 1}` and prints it. Solved with `Arrays.sort()` and with a manual bubble sort.
Key idea: bubble sort compares neighbors and swaps them when they are out of order.
13. Even or odd
Reads an integer and says whether it is even or odd.
Key idea: `number % 2 == 0`. Use `long` for big numbers, because an `int` cannot hold values above about 2.1 billion.
14. Multiple of 10
Checks whether a number is a multiple of 10 with `number % 10 == 0`.
15. Prime number check (1 to 30)
Validates that the number is between 1 and 30 and says whether it is prime.
Key idea: try divisors from 2 while `i * i <= number`. The number 1 is not prime.
16. Number to day of the week
Takes a number from 1 to 7 and prints the matching day (1 = Monday). Keeps asking until the number is valid.
17. Six numbers: min, max and sorting
Reads six numbers and prints the smallest, the largest, and all of them sorted ascending and descending.
Key idea: find the min and max in a single pass, then sort and print backwards for descending order.
18. Relations between three numbers
Reads three numbers and checks whether the third equals the product, the division or the modulo of the first two.
Key idea: uses `double` and guards against division by zero.
19. Kilogram unit converter
Shows a menu (hectograms, decagrams, grams, decigrams, centigrams, milligrams), asks for a value in kilograms and converts it.
Key idea: `switch` stores the conversion factor (10, 100, 1000, and so on), then one multiplication does the conversion.
20. Letters of a word, one per line
Reads a word and prints each letter on its own line using `charAt`.
21. 10x10 table with 1 to 100
Fills a two-dimensional array (10 rows by 10 columns) with the numbers 1 to 100, row by row, and prints it aligned with `printf("%4d")`.
Key idea: two nested loops and a counter that increases on every cell.
22. Cube of a number
Reads a number and prints its cube (`n * n * n`). Works with decimals.
23. Reverse words until "fin"
Reads words and prints each one reversed until the user types `fin`.
Key idea: compare strings with `equals()`, never with `==`. Read again at the end of each loop pass.
24. Asterisk pyramid
Draws a pyramid with 9 asterisks in its base:
```
    *
   ***
  *****
 *******
*********
```
Key idea: on row `r` there are `5 - r` spaces and `2 * r - 1` asterisks.
25. Number pyramid
Draws a triangle of alternating 1s and 0s:
```
1
1 0
1 0 1
1 0 1 0
1 0 1 0 1
```
Key idea: print `1` when the column is even and `0` when it is odd.
26. Password with 3 attempts
Compares user input against a stored password, with up to 3 attempts. Stops as soon as the user gets it right and prints a success message.
Key idea: the loop condition is `attempts < 3 && !correct`, so it ends on success or after the third failure.
What I practiced
Reading and validating user input without crashing the program.
Choosing the right loop (`for`, `while`, `do while`) for each problem.
Breaking a problem into small steps and testing edge cases (invalid input, zero, negative numbers, very large values).
Debugging common mistakes: infinite loops, mismatched braces, integer division and comparing strings with `==`.
Next steps
Object-oriented programming (classes, objects, inheritance).
Collections (`ArrayList`, `HashMap`) and exception handling.
A small project with several classes and unit tests with JUnit.
Test automation with Selenium and Java.
Author
Gustavo Tironi, QA Tester moving into test automation and development.
LinkedIn · GitHub
