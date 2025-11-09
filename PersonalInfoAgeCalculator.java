import java.util.Scanner;

public class PersonalInfoAgeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //  user details
        System.out.print("Enter your full name: ");
        String name = input.nextLine();

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        System.out.print("Enter the current year: ");
        int currentYear = input.nextInt();

        // birth year calculation
        int birthYear = currentYear - age;

        // Display results
        System.out.println("\nHello, " + name + "!");
        System.out.println("You are " + age + " years old.");
        System.out.println("You were born in " + birthYear + ".");

        //  age category
        if (age < 18) {
            System.out.println("You are a minor.");
        } else {
            System.out.println("You are an adult.");
        }

        // Optional: loop to repeat for another person
        System.out.print("\nDo you want to enter another person's info? (yes/no): ");
        input.nextLine(); // clear buffer
        String response = input.nextLine();

        while (response.equalsIgnoreCase("yes")) {
            System.out.print("\nEnter full name: ");
            name = input.nextLine();

            System.out.print("Enter age: ");
            age = input.nextInt();

            System.out.print("Enter current year: ");
            currentYear = input.nextInt();

            birthYear = currentYear - age;

            System.out.println("\nHello, " + name + "!");
            System.out.println("You are " + age + " years old.");
            System.out.println("You were born in " + birthYear + ".");

            if (age < 18) {
                System.out.println("You are a minor.");
            } else {
                System.out.println("You are an adult.");
            }

            System.out.print("\nDo you want to enter another person's info? (yes/no): ");
            input.nextLine();
            response = input.nextLine();
        }

        System.out.println("\nThank you for using the Personal Info & Age Calculator!");
        input.close();
    }
}
