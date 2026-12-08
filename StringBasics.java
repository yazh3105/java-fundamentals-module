import java.util.Arrays;

/**
 * Lesson 3b: String manipulation: methods, StringBuilder, immutability, pool.
 */
public class StringBasics {

    public static void main(String[] args) {
        String s = "  Hello, Java World  ";

        // ---- Core methods ----
        System.out.println("length        : " + s.length());
        System.out.println("trim          : [" + s.trim() + "]");
        s = s.trim();
        System.out.println("charAt(1)     : " + s.charAt(1));
        System.out.println("substring(7)  : " + s.substring(7));
        System.out.println("substring(7,11): " + s.substring(7, 11));
        System.out.println("indexOf('J')  : " + s.indexOf('J'));
        System.out.println("lastIndexOf('o'): " + s.lastIndexOf('o'));
        System.out.println("toUpperCase   : " + s.toUpperCase());
        System.out.println("toLowerCase   : " + s.toLowerCase());
        System.out.println("replace       : " + s.replace("Java", "Python"));
        System.out.println("contains      : " + s.contains("Java"));
        System.out.println("startsWith    : " + s.startsWith("Hello"));
        System.out.println("endsWith      : " + s.endsWith("World"));
        System.out.println("isEmpty       : " + "".isEmpty());
        System.out.println("isBlank       : " + "   ".isBlank());
        System.out.println("repeat        : " + "ab".repeat(3));

        // ---- Comparing ----
        System.out.println("equals        : " + "java".equals("java"));
        System.out.println("equalsIgnore  : " + "Java".equalsIgnoreCase("JAVA"));
        System.out.println("compareTo     : " + "apple".compareTo("banana"));   // negative

        // ---- split and join ----
        String csv = "red,green,blue";
        String[] parts = csv.split(",");
        System.out.println("split         : " + Arrays.toString(parts));
        System.out.println("join          : " + String.join(" | ", parts));

        // ---- char array conversion ----
        char[] chars = "hello".toCharArray();
        Arrays.sort(chars);
        System.out.println("sorted chars  : " + new String(chars));

        // ---- Immutability and the String pool ----
        String a = "java";
        String b = "java";                    // same pooled object
        String c = new String("java");        // new heap object
        System.out.println("a == b         : " + (a == b));           // true
        System.out.println("a == c         : " + (a == c));           // false
        System.out.println("a.equals(c)    : " + a.equals(c));        // true
        a.toUpperCase();                       // result discarded; 'a' never changes
        System.out.println("a unchanged    : " + a);

        // ---- StringBuilder: mutable, efficient for many edits ----
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" is").append(" fun");
        sb.insert(0, ">> ");
        sb.reverse();
        System.out.println("StringBuilder  : " + sb);
        sb.reverse();
        sb.setCharAt(3, 'J');
        sb.deleteCharAt(sb.length() - 1);
        System.out.println("edited         : " + sb);

        // ---- Text blocks (Java 15+) ----
        String block = """
                Line one
                Line two
                """;
        System.out.print(block);

        // ---- String.format ----
        System.out.println(String.format("%s scored %d (%.1f%%)", "Asha", 45, 90.0));
    }
}
