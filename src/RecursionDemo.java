/*
 * Name:        Lesson 17: Recursion (RecursionDemo.java)
 * Description: Recursive countdown and factorial, the loop version of
 *              factorial, a broken recursive method, and recursive
 *              Fibonacci timed to show exponential growth.
 * Created by:  Mr Kowalczewski
 * Last edited: 2026-11-13
 */

/**
 * Lesson 17 demo. A recursive method has to be a method (it calls itself),
 * so the recursive examples sit below main. main runs them in order.
 *
 * @author Mr Kowalczewski
 */
public class RecursionDemo {

    /**
     * Runs each example in order.
     *
     * @param args not used
     */
    public static void main(String[] args) {

        System.out.println("mystery(472) = " + mystery(472));

        stack(3);

        // a method that calls itself: base case n == 0, recursive call countdown(n - 1)
        countdown(3);

        // returning a value: 4! = 4 * 3!
        System.out.println("4! = " + factorial(4));
        System.out.println("6! = " + factorial(6));

        // the loop version gives the same answers
        System.out.println("6! with a loop = " + factorialLoop(6));

        // infinite recursion: uncomment to see a StackOverflowError
        // brokenCountdown(3);

        // exponential growth: each fib call makes two more calls
        for (int n = 30; n <= 40; n = n + 5) {
            long start = System.currentTimeMillis();
            int answer = fib(n);
            long time = System.currentTimeMillis() - start;
            System.out.println("fib(" + n + ") = " + answer + "  took " + time + " ms");
        }
    }

    /**
     * Counts down from n, then prints Liftoff!
     *
     * @param n the number to count down from
     */
    public static void countdown(int n) {
        if (n == 0) {
            System.out.println("Liftoff!"); // base case: stop
        } else {
            System.out.println(n);
            countdown(n - 1); // recursive call: a smaller problem
        }
    }

    /**
     * Works out n! recursively.
     *
     * Precondition: n is at least 1.
     *
     * @param n the number
     * @return n * (n - 1) * ... * 1
     */
    public static int factorial(int n) {
        if (n == 1) {
            return 1; // base case
        }
        return n * factorial(n - 1); // recursive case
    }

    /**
     * Works out n! with a loop instead.
     *
     * @param n the number
     * @return n * (n - 1) * ... * 1
     */
    public static int factorialLoop(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

    /**
     * Never stops: the recursive call passes n, not n - 1, so it never
     * reaches the base case.
     *
     * @param n the number to count down from
     */
    public static void brokenCountdown(int n) {
        if (n == 0) {
            System.out.println("Liftoff!");
        } else {
            System.out.println(n);
            brokenCountdown(n); // the call isn't smaller
        }
    }

    /**
     * Works out the nth Fibonacci number recursively. Correct, but slow.
     *
     * @param n the position in the sequence (0, 1, 1, 2, 3, 5, ...)
     * @return the nth Fibonacci number
     */
    public static int fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2); // two recursive calls
    }

    public static int mystery(int n) {
        if (n < 10) {
            return n;
        }
        return n % 10 + mystery(n / 10);
    }

    public static void stack(int n) {
        if (n > 0) {
            stack(n - 1);
            System.out.print(n + " ");
        }
    }

}
