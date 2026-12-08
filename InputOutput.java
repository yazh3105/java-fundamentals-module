import java.util.Scanner;

/**
 * Lesson 2c: Console input and output.
 *
 * Run it and type values when prompted.
 */
public class InputOutput {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ---- Reading different types ----
        System.out.print("Enter your name: ");
        String name = sc.nextLine();                 // whole line

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.print("Are you a student (true/false)? ");
        boolean student = sc.nextBoolean();

        // ---- Output styles ----
        System.out.println("\n--- println ---");
        System.out.println("Name: " + name);

        System.out.println("\n--- print (no newline) ---");
        System.out.print("Age: ");
        System.out.print(age);
        System.out.println();

        System.out.println("\n--- printf (formatted) ---");
        System.out.printf("Name   : %s%n", name);       // %s string
        System.out.printf("Age    : %d%n", age);        // %d integer
        System.out.printf("CGPA   : %.2f%n", cgpa);     // %.2f 2 decimals
        System.out.printf("Student: %b%n", student);    // %b boolean
        System.out.printf("Padded : [%8d] [%-8d]%n", age, age);

        // ---- Reading several numbers on one line ----
        System.out.print("\nEnter two integers separated by space: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("Sum = " + (x + y));

        // ---- Classic pitfall: nextInt() leaves the newline behind ----
        sc.nextLine();                                  // consume leftover newline
        System.out.print("Enter your city: ");
        String city = sc.nextLine();
        System.out.println("City: " + city);

        sc.close();
    }
}
