# ICS 4U0 — Lesson 17: Recursion

## Exercise

A party store builds pyramids of stacked cups for its window display. The top row has 1 cup, and each row below has one more. `src/CupPyramid.java` draws the pyramid and counts the cups. Its `main` is finished, but the two methods it calls are not.

Write the body of each method from its Javadoc:

1. **`totalCups(rows)`** returns the number of cups in a pyramid with that many rows. A pyramid with 4 rows is a bottom row of 4 cups sitting on top of... a pyramid with 3 rows.
2. **`buildRow(cups)`** returns one row as a String: a `U` for each cup, with one space between cups. `buildRow(3)` returns `"U U U"`.

Everything you need is from Lesson 17:

- a **base case** that answers without calling the method again,
- a **recursive case** that calls the method on a **smaller** problem,
- using the result of the recursive call to **finish the job**.

- **Both methods must be recursive. No `for` or `while` loops** inside them (a test checks).
- **Don't change `main` or the method headers.**
- For each method, answer the three design questions from Section 2 of the lesson before you write any code.

---

## Input

| Line | Value | Type |
|------|-------|------|
| 1 | Number of rows | whole number (at least 1) |

Example input:

```
4
```

---

## Output

```
<the pyramid, one row per line, top row first>
Total cups: <total>
```

For the example input above, the program must print **exactly**:

```
   U
  U U
 U U U
U U U U
Total cups: 10
```

Every space must match. `main` already adds the spaces at the start of each row, so `buildRow` only builds the cups.

---

## Testing

- Test your code yourself first.
- Open the **Testing** panel from the sidebar (flask icon) and click ▶ **Run Tests**.

A green check next to a test means it passed; a red X means it failed and will show you the expected vs. actual output.
