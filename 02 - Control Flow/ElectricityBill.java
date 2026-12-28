import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units: ");
        int units = sc.nextInt();
        int bill;

        if (units <= 100) bill = units * 5;
        else if (units <= 200) bill = units * 7;
        else bill = units * 10;

        System.out.println("Total Bill: ₹" + bill);
    }
}