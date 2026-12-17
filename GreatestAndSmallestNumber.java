import java.util.Scanner;

public class GreatestAndSmallestNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many numbers do you want to enter? ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Please enter a positive count greater than 0.");
            scanner.close();
            return;
        }

        System.out.print("Enter number 1: ");
        double first = scanner.nextDouble();
        double greatest = first;
        double smallest = first;

        for (int i = 2; i <= count; i++) {
            System.out.print("Enter number " + i + ": ");
            double current = scanner.nextDouble();

            if (current > greatest) {
                greatest = current;
            }
            if (current < smallest) {
                smallest = current;
            }
        }

        System.out.println("Greatest number: " + greatest);
        System.out.println("Smallest number: " + smallest);

        scanner.close();
    }
}