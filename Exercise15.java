import java.util.Scanner;

public class Exercise15 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of invoices: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        Invoice[] invoices = new Invoice[n];

        for (int i = 0; i < n; i++) {

            System.out.println("Invoice " + (i + 1));

            System.out.print("Enter part number: ");
            String partNumber = scanner.nextLine();

            System.out.print("Enter part description: ");
            String description = scanner.nextLine();

            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();

            System.out.print("Enter price per item: ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            invoices[i] = new Invoice(partNumber, description, quantity, price);
        }

        System.out.println();
        System.out.println("Invoice Details:");

        for (int i = 0; i < invoices.length; i++) {
            System.out.println(invoices[i]);
        }

        scanner.close();
    }
}
