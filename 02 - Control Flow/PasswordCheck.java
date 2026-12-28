import java.util.Scanner;

public class PasswordCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String correct = "admin123";
        String input = "";

        while (!input.equals(correct)) {
            System.out.print("Enter password: ");
            input = sc.nextLine();

            if (!input.equals(correct))
                System.out.println("Wrong! Try again.");
        }

        System.out.println("Login Successful!");
    }
}