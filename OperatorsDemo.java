/**
 * Lesson 2b: All the operator families in Java.
 */
public class OperatorsDemo {

    public static void main(String[] args) {
        int a = 10, b = 3;

        // ---- Arithmetic ----
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));   // integer division -> 3
        System.out.println("a % b = " + (a % b));   // remainder -> 1

        // ---- Increment / decrement ----
        int x = 5;
        System.out.println("x++ = " + (x++) + " (x is now " + x + ")");  // post: use, then add
        System.out.println("++x = " + (++x) + " (x is now " + x + ")");  // pre : add, then use

        // ---- Relational (result is boolean) ----
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a >  b : " + (a > b));
        System.out.println("a <= b : " + (a <= b));

        // ---- Logical ----
        boolean p = true, q = false;
        System.out.println("p && q : " + (p && q));
        System.out.println("p || q : " + (p || q));
        System.out.println("!p     : " + (!p));

        // Short-circuit: right side is skipped when the result is already known.
        int zero = 0;
        boolean safe = (zero != 0) && (10 / zero > 1);   // no ArithmeticException
        System.out.println("short-circuit safe = " + safe);

        // ---- Assignment / compound assignment ----
        int n = 20;
        n += 5;   // 25
        n -= 3;   // 22
        n *= 2;   // 44
        n /= 4;   // 11
        n %= 4;   // 3
        System.out.println("n = " + n);

        // ---- Ternary ----
        int age = 19;
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Status: " + status);

        // ---- Bitwise ----
        int m = 5, k = 3;                       // 101 and 011
        System.out.println("m & k  = " + (m & k));    // 001 = 1
        System.out.println("m | k  = " + (m | k));    // 111 = 7
        System.out.println("m ^ k  = " + (m ^ k));    // 110 = 6
        System.out.println("~m     = " + (~m));       // -6
        System.out.println("m << 1 = " + (m << 1));   // 10
        System.out.println("m >> 1 = " + (m >> 1));   // 2

        // ---- Operator precedence ----
        System.out.println("2 + 3 * 4   = " + (2 + 3 * 4));     // 14
        System.out.println("(2 + 3) * 4 = " + ((2 + 3) * 4));   // 20
    }
}
