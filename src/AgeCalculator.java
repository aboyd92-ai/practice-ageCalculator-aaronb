import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {

        // Create Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for their age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Calculate years until 100
        int yearsLeft = 100 - age;

        System.out.println("You have " + yearsLeft + " years until you are 100 years old.");

        scanner.close();
    }
}