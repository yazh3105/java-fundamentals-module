import java.util.Arrays;

/**
 * Lesson 3a: Arrays: 1D, 2D, common operations and utilities.
 */
public class ArrayBasics {

    public static void main(String[] args) {
        // ---- Declaring and initialising ----
        int[] a = new int[5];                 // default values are 0
        int[] b = {5, 2, 9, 1, 7};
        a[0] = 10;
        System.out.println("a = " + Arrays.toString(a));
        System.out.println("b.length = " + b.length);      // field, not a method

        // ---- Traversal ----
        for (int i = 0; i < b.length; i++) System.out.print(b[i] + " ");
        System.out.println();

        // ---- Sum, min, max, average ----
        int sum = 0, max = b[0], min = b[0];
        for (int x : b) {
            sum += x;
            if (x > max) max = x;
            if (x < min) min = x;
        }
        System.out.println("sum=" + sum + ", max=" + max + ", min=" + min
                + ", avg=" + (double) sum / b.length);

        // ---- Reverse in place ----
        int[] r = b.clone();
        for (int i = 0, j = r.length - 1; i < j; i++, j--) {
            int t = r[i]; r[i] = r[j]; r[j] = t;
        }
        System.out.println("reversed = " + Arrays.toString(r));

        // ---- Linear search ----
        int target = 9, index = -1;
        for (int i = 0; i < b.length; i++) {
            if (b[i] == target) { index = i; break; }
        }
        System.out.println(target + " found at index " + index);

        // ---- Utilities from java.util.Arrays ----
        int[] c = {9, 3, 7, 1, 5};
        Arrays.sort(c);
        System.out.println("sorted       = " + Arrays.toString(c));
        System.out.println("binarySearch = " + Arrays.binarySearch(c, 7));   // array must be sorted
        int[] copy = Arrays.copyOf(c, 7);                                    // pads with 0
        System.out.println("copyOf       = " + Arrays.toString(copy));
        System.out.println("equals       = " + Arrays.equals(c, c.clone()));
        int[] filled = new int[4];
        Arrays.fill(filled, 8);
        System.out.println("fill         = " + Arrays.toString(filled));

        // ---- Bubble sort (manual) ----
        int[] d = {64, 34, 25, 12, 22};
        for (int i = 0; i < d.length - 1; i++) {
            for (int j = 0; j < d.length - 1 - i; j++) {
                if (d[j] > d[j + 1]) { int t = d[j]; d[j] = d[j + 1]; d[j + 1] = t; }
            }
        }
        System.out.println("bubble sort  = " + Arrays.toString(d));

        // ---- 2D arrays ----
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("\nMatrix:");
        for (int[] row : matrix) System.out.println(Arrays.toString(row));

        int diag = 0;
        for (int i = 0; i < matrix.length; i++) diag += matrix[i][i];
        System.out.println("Main diagonal sum = " + diag);

        // Transpose
        int[][] t = new int[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) t[j][i] = matrix[i][j];
        System.out.println("Transpose:");
        for (int[] row : t) System.out.println(Arrays.toString(row));

        // ---- Common pitfall: ArrayIndexOutOfBoundsException ----
        try {
            System.out.println(b[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
