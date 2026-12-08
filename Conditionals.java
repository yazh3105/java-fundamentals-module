/**
 * Lesson 2d: Conditional logic: if / else if / else, switch, ternary.
 */
public class Conditionals {

    public static void main(String[] args) {
        // ---- if / else if / else ----
        int marks = 82;
        if (marks >= 90) {
            System.out.println("Grade: O");
        } else if (marks >= 80) {
            System.out.println("Grade: A+");
        } else if (marks >= 70) {
            System.out.println("Grade: A");
        } else if (marks >= 50) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: Fail");
        }

        // ---- Nested conditions ----
        int a = 12, b = 25, c = 7;
        int largest;
        if (a >= b) {
            largest = (a >= c) ? a : c;
        } else {
            largest = (b >= c) ? b : c;
        }
        System.out.println("Largest of " + a + ", " + b + ", " + c + " = " + largest);

        // ---- Classic switch (needs break to avoid fall-through) ----
        int day = 3;
        switch (day) {
            case 1:  System.out.println("Monday");    break;
            case 2:  System.out.println("Tuesday");   break;
            case 3:  System.out.println("Wednesday"); break;
            default: System.out.println("Other day");
        }

        // ---- Modern switch expression (Java 14+) ----
        String type = switch (day) {
            case 6, 7 -> "Weekend";
            case 1, 2, 3, 4, 5 -> "Weekday";
            default -> "Invalid";
        };
        System.out.println("Day type: " + type);

        // ---- switch on String ----
        String cmd = "stop";
        switch (cmd) {
            case "start": System.out.println("Starting"); break;
            case "stop":  System.out.println("Stopping"); break;
            default:      System.out.println("Unknown");
        }

        // ---- Leap year (combined conditions) ----
        int year = 2024;
        boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println(year + (leap ? " is a leap year" : " is not a leap year"));

        // ---- Strings: use equals(), never == ----
        String s1 = new String("java");
        String s2 = new String("java");
        System.out.println("s1 == s2      : " + (s1 == s2));        // false (different objects)
        System.out.println("s1.equals(s2) : " + s1.equals(s2));     // true  (same content)
    }
}
