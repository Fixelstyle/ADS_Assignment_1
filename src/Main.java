import java.util.Scanner;

public class Main {

    // task1 Sum of squares

    // Time Complexity=O(n)
    // the function calls itself n times, decreasing n by 1 each time

    // Space Complexity=O(n)
    // recursive calls are stored in the call stack (n calls)

    public static int sumOfSquares(int n) {
        if (n == 1) {
            return 1;
        }
        return n * n + sumOfSquares(n - 1);
    }

    // task2 sum of array

    // Time Complexity=O(n)
    // each element is processed once through recursive calls

    // Space Complexity=O(n)
    // recursion depth equals number of elements (n)

    public static int sumArray(int[] arr, int n) {
        if (n == 0) {
            return 0;
        }
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    //  task3 sum of powers

    // Time Complexity=O(n)
    // function performs n recursive calls (from n to 0)

    // Space Complexity=O(n)
    // recursion stack contains n calls

    public static int sumPowers(int b, int n) {
        if (n == 0) {
            return 1; // b^0 = 1
        }
        return (int)Math.pow(b, n) + sumPowers(b, n - 1);
    }

    //  task4 Reverse output

    // Time Complexity=O(n)
    // each number is processed once through recursion

    // Space Complexity=O(n)
    // recursion depth equals number of inputs (n)

    public static void reversePrint(int n, Scanner sc) {
        if (n == 0) {
            return;
        }

        int x = sc.nextInt();     // читаем число
        reversePrint(n - 1, sc);  // рекурсивный вызов
        System.out.print(x + " "); // вывод после рекурсии (реверс)
    }

    // main method

    public static void main(String[] args) {

        // task1 test
        int n1 = 3;
        System.out.println("Task1 (Sum of squares): " + sumOfSquares(n1));

        // task2 test
        int[] arr = {1, 2, 3, 4};
        System.out.println("Task2 (Sum of array): " + sumArray(arr, arr.length));

        // task3 test
        int b = 4;
        int n3 = 3;
        System.out.println("Task3 (Sum of powers): " + sumPowers(b, n3));

        // task4 test
        Scanner sc = new Scanner(System.in);
        System.out.println("Task4 (Enter n and then n numbers):");

        int n4 = sc.nextInt();
        reversePrint(n4, sc);

        sc.close();
    }
}