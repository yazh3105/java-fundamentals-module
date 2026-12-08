import java.util.Arrays;

/**
 * Lesson 3c: Logic-building problems with solutions.
 * Each problem is a static method so you can test it quickly from main.
 */
public class LogicBuilding {

    // 1. Reverse a string
    static String reverse(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) sb.append(s.charAt(i));
        return sb.toString();
    }

    // 2. Palindrome check (ignores case and non-alphanumerics)
    static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) i++;
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) j--;
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) return false;
            i++; j--;
        }
        return true;
    }

    // 3. Count vowels
    static int countVowels(String s) {
        int count = 0;
        for (char ch : s.toLowerCase().toCharArray())
            if ("aeiou".indexOf(ch) >= 0) count++;
        return count;
    }

    // 4. Prime check (trial division up to sqrt(n))
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; (long) i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    // 5. Fibonacci: first n terms
    static long[] fibonacci(int n) {
        long[] f = new long[n];
        for (int i = 0; i < n; i++) f[i] = (i < 2) ? i : f[i - 1] + f[i - 2];
        return f;
    }

    // 6. Factorial
    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    // 7. Largest and second-largest in one pass
    static int[] largestTwo(int[] a) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : a) {
            if (x > first) { second = first; first = x; }
            else if (x > second && x != first) second = x;
        }
        return new int[]{first, second};
    }

    // 8. Rotate array right by k positions (reversal algorithm, O(n) time, O(1) space)
    static void rotateRight(int[] a, int k) {
        int n = a.length;
        if (n == 0) return;
        k %= n;
        reverse(a, 0, n - 1);
        reverse(a, 0, k - 1);
        reverse(a, k, n - 1);
    }

    private static void reverse(int[] a, int i, int j) {
        while (i < j) { int t = a[i]; a[i++] = a[j]; a[j--] = t; }
    }

    // 9. Armstrong number (e.g. 153 = 1^3 + 5^3 + 3^3)
    static boolean isArmstrong(int n) {
        int digits = String.valueOf(n).length(), sum = 0, t = n;
        while (t > 0) {
            sum += (int) Math.pow(t % 10, digits);
            t /= 10;
        }
        return sum == n;
    }

    // 10. GCD (Euclid) and LCM
    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }
    static int lcm(int a, int b) { return a / gcd(a, b) * b; }

    // 11. Anagram check
    static boolean isAnagram(String a, String b) {
        char[] x = a.replaceAll("\\s", "").toLowerCase().toCharArray();
        char[] y = b.replaceAll("\\s", "").toLowerCase().toCharArray();
        Arrays.sort(x);
        Arrays.sort(y);
        return Arrays.equals(x, y);
    }

    // 12. Character frequency (lowercase letters)
    static int[] letterFrequency(String s) {
        int[] freq = new int[26];
        for (char ch : s.toLowerCase().toCharArray())
            if (ch >= 'a' && ch <= 'z') freq[ch - 'a']++;
        return freq;
    }

    // 13. First non-repeating character
    static char firstUnique(String s) {
        int[] freq = new int[256];
        for (char ch : s.toCharArray()) freq[ch]++;
        for (char ch : s.toCharArray()) if (freq[ch] == 1) return ch;
        return '\0';
    }

    // 14. Two-sum on an unsorted array (brute force; returns indices or null)
    static int[] twoSum(int[] a, int target) {
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if (a[i] + a[j] == target) return new int[]{i, j};
        return null;
    }

    // 15. Remove duplicates from a sorted array in place; returns new length
    static int removeDuplicatesSorted(int[] a) {
        if (a.length == 0) return 0;
        int w = 1;
        for (int r = 1; r < a.length; r++)
            if (a[r] != a[w - 1]) a[w++] = a[r];
        return w;
    }

    public static void main(String[] args) {
        System.out.println("1. reverse(\"hello\")              = " + reverse("hello"));
        System.out.println("2. isPalindrome(\"A man, a plan, a canal: Panama\") = "
                + isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println("3. countVowels(\"Education\")      = " + countVowels("Education"));
        System.out.println("4. isPrime(97)                   = " + isPrime(97));
        System.out.println("5. fibonacci(10)                 = " + Arrays.toString(fibonacci(10)));
        System.out.println("6. factorial(10)                 = " + factorial(10));
        System.out.println("7. largestTwo                    = "
                + Arrays.toString(largestTwo(new int[]{12, 45, 7, 45, 30, 44})));

        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        rotateRight(arr, 3);
        System.out.println("8. rotateRight({1..7}, 3)        = " + Arrays.toString(arr));

        System.out.println("9. isArmstrong(153)              = " + isArmstrong(153));
        System.out.println("10. gcd(48,18) / lcm(48,18)      = " + gcd(48, 18) + " / " + lcm(48, 18));
        System.out.println("11. isAnagram(\"listen\",\"silent\") = " + isAnagram("listen", "silent"));
        System.out.println("12. frequency of 'a' in \"banana\" = " + letterFrequency("banana")[0]);
        System.out.println("13. firstUnique(\"swiss\")         = " + firstUnique("swiss"));
        System.out.println("14. twoSum({2,7,11,15}, 9)       = "
                + Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));

        int[] sorted = {1, 1, 2, 2, 3, 4, 4};
        int len = removeDuplicatesSorted(sorted);
        System.out.println("15. removeDuplicatesSorted       = "
                + Arrays.toString(Arrays.copyOf(sorted, len)));
    }
}
