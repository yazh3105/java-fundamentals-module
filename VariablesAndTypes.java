/**
 * Lesson 2a: Variables, primitive data types, type casting, constants.
 */
public class VariablesAndTypes {

    public static void main(String[] args) {
        // ---- 8 primitive types ----
        byte    b = 127;               // 8-bit,  -128 to 127
        short   s = 32_000;            // 16-bit
        int     i = 2_000_000_000;     // 32-bit (most common integer type)
        long    l = 9_000_000_000L;    // 64-bit, needs L suffix
        float   f = 3.14f;             // 32-bit decimal, needs f suffix
        double  d = 3.14159265359;     // 64-bit decimal (default for decimals)
        char    c = 'A';               // 16-bit Unicode character
        boolean flag = true;           // true or false

        System.out.println("byte=" + b + ", short=" + s + ", int=" + i);
        System.out.println("long=" + l + ", float=" + f + ", double=" + d);
        System.out.println("char=" + c + ", boolean=" + flag);

        // ---- Min / max values ----
        System.out.println("int range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("long max : " + Long.MAX_VALUE);

        // ---- Widening (automatic) vs narrowing (explicit cast) ----
        int small = 100;
        double widened = small;            // int -> double, automatic
        double pi = 9.99;
        int narrowed = (int) pi;           // double -> int, explicit; truncates to 9
        System.out.println("widened=" + widened + ", narrowed=" + narrowed);

        // char <-> int
        char letter = 'A';
        int code = letter;                 // 65
        char next = (char) (letter + 1);   // 'B'
        System.out.println("code=" + code + ", next=" + next);

        // ---- Integer overflow wraps around silently ----
        int max = Integer.MAX_VALUE;
        System.out.println("max + 1 = " + (max + 1));

        // ---- Integer vs decimal division ----
        System.out.println("7 / 2   = " + (7 / 2));      // 3
        System.out.println("7 / 2.0 = " + (7 / 2.0));    // 3.5

        // ---- Constants ----
        final double GST_RATE = 0.18;
        System.out.println("GST rate = " + GST_RATE);

        // ---- var (Java 10+): type inferred by the compiler ----
        var message = "Type inference";
        System.out.println(message);

        // ---- Reference type: String ----
        String name = "Yazhini";
        System.out.println("Name length = " + name.length());
    }
}
