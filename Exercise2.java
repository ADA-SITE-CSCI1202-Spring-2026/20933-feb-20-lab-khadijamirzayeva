import java.util.Scanner;

public class Exercise2 {

    public static int min(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    public static int max(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int[] minMax(int[] arr) {
        int min = arr[0];
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return new int[]{min, max};
    }

    public static void main(String[] args) {

        if (args.length > 0) {
            int[] arr = new int[args.length];
            for (int i = 0; i < args.length; i++) {
                arr[i] = Integer.parseInt(args[i]);
            }
            int[] result = minMax(arr);
            System.out.println("Min (Command Line): " + result[0]);
            System.out.println("Max (Command Line): " + result[1]);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        int[] arr2 = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr2[i] = scanner.nextInt();
        }

        int[] result2 = minMax(arr2);
        System.out.println("Min (Scanner): " + result2[0]);
        System.out.println("Max (Scanner): " + result2[1]);

        scanner.close();
    }
}
