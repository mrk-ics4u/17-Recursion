# Lesson 17 - Recursion

A **recursive** method is a method that calls itself. Each call hands a slightly smaller version of the problem to the next call, until the problem is so small the answer is obvious.

---

## 1. A Method That Calls Itself

```java
public static void countdown(int n) {
    if (n == 0) {
        System.out.println("Liftoff!");   // base case: stop
    } else {
        System.out.println(n);
        countdown(n - 1);                 // recursive call: a smaller problem
    }
}
```

`countdown(3)` prints `3`, `2`, `1`, `Liftoff!`.

Every recursive method has two parts:

| Part | Its job | In `countdown` |
|---|---|---|
| **Base case** | Answers without calling itself. This is what stops the recursion. | `n == 0` |
| **Recursive case** | Calls itself on a **smaller** problem, one step closer to the base case. | `countdown(n - 1)` |

Recursion is another way to repeat, like a loop. The parameter `n` does the job a loop counter would.

---

## 2. Returning a Value

`5!` (5 factorial) is `5 * 4 * 3 * 2 * 1`. Notice that `5!` is just `5 * 4!`. The problem contains a smaller copy of itself, which is the sign recursion will work.

```java
public static int factorial(int n) {
    if (n == 1) {
        return 1;                      // base case
    }
    return n * factorial(n - 1);       // recursive case
}
```

To design a recursive method, answer three questions:

1. **What's the smallest version I can answer straight away?** That's the base case (`1! = 1`).
2. **If someone handed me the answer to the next-smaller version, how would I finish the job?** That's the recursive case (`n * factorial(n - 1)`).
3. **Does every call get closer to the base case?** `n - 1` counts down to `1`, so yes.

---

## 3. Tracing: The Call Stack

Each call gets **its own copy** of `n`. A call can't finish until the call it made returns, so the calls pile up and wait:

```
factorial(4)
= 4 * factorial(3)
      = 3 * factorial(2)
            = 2 * factorial(1)
                  = 1                  base case: start coming back
            = 2 * 1 = 2
      = 3 * 2 = 6
= 4 * 6 = 24
```

Going down, nothing is multiplied yet. Coming back up, each waiting call finishes its own line. Java keeps the waiting calls on the **call stack**.

Anything written **after** the recursive call happens on the way back up, so it runs in reverse order. Question 2 in the practice below shows this.

> **AP students:** On the AP exam, recursion only appears in multiple choice, and you trace it rather than write it. Draw the stack like the one above for every practice question until it's automatic.

---

## 4. Recursion or a Loop?

Anything you can write recursively you can also write with a loop, and the other way around:

```java
public static int factorialLoop(int n) {
    int result = 1;
    for (int i = 2; i <= n; i++) {
        result = result * i;
    }
    return result;
}
```

**Use a loop** when the job is "do this `n` times" or "go through every element once". That's most everyday code. A loop is usually faster and uses less memory, because every recursive call takes up space on the call stack until it returns.

**Use recursion** when the problem is made of smaller copies of itself:

- folders inside folders inside folders
- a fractal (a picture made of smaller copies of the same picture)
- binary search (search one half the same way)
- merge sort (sort each half the same way, then merge them)

For problems like these, the recursive version is much shorter and easier to read than the loop version. Factorial is a teaching example: in real code you'd use the loop.

---

## 5. Common Pitfalls

**Infinite recursion.** If the base case is missing, or the calls never reach it, the method keeps calling itself until Java runs out of stack space and crashes with a `StackOverflowError`. Three ways it happens:

```java
countdown(n);         // the call isn't smaller: n never changes
countdown(n + 1);     // the call goes the wrong way
countdown(n - 2);     // countdown(3) goes 3, 1, -1, ... and skips 0
```

The last one is fixed with a safer base case: `if (n <= 0)` instead of `if (n == 0)`.

**Forgetting to use the result.** `return factorial(n - 1);` calls itself correctly and reaches the base case, but it drops the `n *`, so every answer is `1`. The recursive call gives you the answer to the smaller problem. You still have to finish the job.

**Exponential growth.** Fibonacci numbers (`0, 1, 1, 2, 3, 5, 8, ...`) each add the two before them:

```java
public static int fib(int n) {
    if (n <= 1) {
        return n;
    }
    return fib(n - 1) + fib(n - 2);    // two recursive calls
}
```

It's correct, but every call makes **two** more calls, and they repeat each other's work. `fib(5)` calls `fib(3)` twice and `fib(2)` three times:

| Call | Method calls made |
|---|---|
| `fib(5)` | 15 |
| `fib(30)` | about 2.7 million |
| `fib(40)` | about 331 million |

A loop that keeps the last two numbers does `fib(40)` in 40 steps. A recursive algorithm is only **efficient** if it doesn't solve the same smaller problem over and over.

---

## 6. Tracing Practice

Work these out on paper first, then check by running them.

**1.** What does `mystery(472)` return?

```java
public static int mystery(int n) {
    if (n < 10) {
        return n;
    }
    return n % 10 + mystery(n / 10);
}
```

**2.** What does `stack(3)` print?

```java
public static void stack(int n) {
    if (n > 0) {
        stack(n - 1);
        System.out.print(n + " ");
    }
}
```

**3.** (AP extension) What does `flip("java")` return, and how many times is `flip` called?

```java
public static String flip(String s) {
    if (s.length() <= 1) {
        return s;
    }
    return flip(s.substring(1)) + s.substring(0, 1);
}
```

---

## Try It Yourself

Run the companion file from the `src` folder:

```bash
javac RecursionDemo.java
java RecursionDemo
```

The Fibonacci timings at the end take a few seconds. That's the point.

Then work on the exercise in `CupPyramid.java`.

---

## Course Expectations

### ICS 4U

"I can design a simple recursive method with a base case and a recursive case, trace it, decide whether recursion or a loop fits a problem, and spot infinite recursion and exponential growth" is a requirement of the course (A3.6, C2.4) and will be expected in your programming project.

### AP Expectations

The following are expectations of the AP exam and will show up on the final exam:

- A recursive method is a method that calls itself. It has at least one base case, which halts the recursion, and at least one recursive call. Recursion is another form of repetition (Topic 4.16, 4.16.A.1)
- Each recursive call has its own set of local variables, including the parameters. Parameter values capture the progress of the recursion, like a loop control variable does for a loop (4.16.A.2)
- Any recursive solution can be written with iteration, and the other way around (4.16.A.3)
- Recursion can be used to traverse `String` objects, arrays, and `ArrayList` objects (Topic 4.17, 4.17.A.1)
- You trace recursion on the exam (multiple choice only). Writing recursive code is outside the AP exam's scope
