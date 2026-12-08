/**
 * Lesson 2e: Loops and loop control, plus nested-loop patterns.
 */
public class LoopsDemo {

    public static void main(String[] args) {
        // ---- for ----
        System.out.print("for      : ");
        for (int i = 1; i <= 5; i++) System.out.print(i + " ");
        System.out.println();

        // ---- while (condition checked first) ----
        System.out.print("while    : ");
        int n = 5;
        while (n > 0) { System.out.print(n + " "); n--; }
        System.out.println();

        // ---- do-while (runs at least once) ----
        System.out.print("do-while : ");
        int k = 10;
        do { System.out.print(k + " "); k++; } while (k < 5);
        System.out.println();

        // ---- Enhanced for (for-each) ----
        int[] nums = {4, 8, 15, 16, 23, 42};
        System.out.print("for-each : ");
        for (int v : nums) System.out.print(v + " ");
        System.out.println();

        // ---- break and continue ----
        System.out.print("break    : ");
        for (int i = 1; i <= 10; i++) {
            if (i == 6) break;                 // leave the loop
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("continue : ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;          // skip even numbers
            System.out.print(i + " ");
        }
        System.out.println();

        // ---- Labeled break out of nested loops ----
        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i * j == 4) {
                    System.out.println("Found i*j==4 at i=" + i + ", j=" + j);
                    break outer;
                }
            }
        }

        // ---- Multiplication table ----
        System.out.println("\nTable of 7:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("7 x " + i + " = " + (7 * i));
        }

        // ---- Pattern: right triangle ----
        System.out.println("\nTriangle:");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }

        // ---- Pattern: pyramid ----
        System.out.println("\nPyramid:");
        int rows = 5;
        for (int i = 1; i <= rows; i++) {
            for (int s = 0; s < rows - i; s++) System.out.print(" ");
            for (int j = 0; j < 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }

        // ---- Sum of digits (while loop idiom) ----
        int number = 98765, sum = 0, temp = number;
        while (temp > 0) { sum += temp % 10; temp /= 10; }
        System.out.println("\nSum of digits of " + number + " = " + sum);
    }
}
