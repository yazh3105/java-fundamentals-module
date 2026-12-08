/**
 * Practice sheet: try to solve each TODO yourself first, then compare with
 * LogicBuilding.java and the checks in main().
 *
 * Run: java PracticeProblems.java
 * Each check prints PASS or FAIL.
 */
public class PracticeProblems {

    // TODO 1: return the sum of all even numbers in the array
    static int sumOfEvens(int[] a) {
        int sum = 0;
        for (int x : a) if (x % 2 == 0) sum += x;
        return sum;
    }

    // TODO 2: count how many words are in the sentence (words separated by spaces)
    static int wordCount(String s) {
        s = s.trim();
        return s.isEmpty() ? 0 : s.split("\\s+").length;
    }

    // TODO 3: return true if the array is sorted in ascending order
    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i] < a[i - 1]) return false;
        return true;
    }

    // TODO 4: return the number reversed (1234 -> 4321)
    static int reverseNumber(int n) {
        int rev = 0;
        while (n > 0) { rev = rev * 10 + n % 10; n /= 10; }
        return rev;
    }

    // TODO 5: convert decimal to binary string (10 -> "1010")
    static String toBinary(int n) {
        if (n == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (n > 0) { sb.append(n % 2); n /= 2; }
        return sb.reverse().toString();
    }

    // TODO 6: return the missing number from an array containing 1..n with one missing
    static int missingNumber(int[] a) {
        int n = a.length + 1;
        int expected = n * (n + 1) / 2;
        int actual = 0;
        for (int x : a) actual += x;
        return expected - actual;
    }

    // TODO 7: capitalise the first letter of every word ("hello java" -> "Hello Java")
    static String capitalizeWords(String s) {
        StringBuilder sb = new StringBuilder();
        for (String w : s.trim().split("\\s+")) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
        }
        return sb.toString();
    }

    // TODO 8: print a number triangle and return the number of rows printed
    //   1
    //   1 2
    //   1 2 3
    static int numberTriangle(int rows) {
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) System.out.print(j + " ");
            System.out.println();
        }
        return rows;
    }

    private static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
    }

    public static void main(String[] args) {
        check("sumOfEvens",       sumOfEvens(new int[]{1, 2, 3, 4, 5, 6}) == 12);
        check("wordCount",        wordCount("  Java is   fun ") == 3);
        check("isSorted",         isSorted(new int[]{1, 2, 2, 5}) && !isSorted(new int[]{3, 1}));
        check("reverseNumber",    reverseNumber(1234) == 4321);
        check("toBinary",         toBinary(10).equals("1010"));
        check("missingNumber",    missingNumber(new int[]{1, 2, 4, 5}) == 3);
        check("capitalizeWords",  capitalizeWords("hello java world").equals("Hello Java World"));
        check("numberTriangle",   numberTriangle(3) == 3);
    }
}
