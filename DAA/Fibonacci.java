import java.util.Scanner;

public class Fibonacci {
    static int calls = 0;

    // Recursive: time O(2^n), space O(n) for the call stack
    static int fibRec(int n) {
        calls++;
        if (n <= 1) return n;
        return fibRec(n - 1) + fibRec(n - 2);
    }

    // Non-recursive: time O(n), space O(1)
    static int fibIter(int n) {
        if (n <= 1) return n;
        int a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Series: ");
        for (int i = 0; i < n; i++) System.out.print(fibIter(i) + " ");
        System.out.println();

        System.out.println("Iterative F(" + n + ") = " + fibIter(n) + "   time O(n), space O(1)");
        System.out.println("Recursive F(" + n + ") = " + fibRec(n) + "   time O(2^n), space O(n), calls = " + calls);
    }
}
