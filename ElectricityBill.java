
import java.util.Scanner;

class ElectricityBill {

    int consumerId;
    String name;
    int units;
    double billAmount;

    // Constructor
    ElectricityBill(int consumerId, String name, int units) {
        this.consumerId = consumerId;
        this.name = name;
        this.units = units;
    }

    // Calculate electricity bill
    void calculateBill() {

        if (units <= 100) {
            billAmount = units * 1.50;
        }
        else if (units <= 200) {
            billAmount = (100 * 1.50) +
                         ((units - 100) * 2.50);
        }
        else if (units <= 300) {
            billAmount = (100 * 1.50) +
                         (100 * 2.50) +
                         ((units - 200) * 3.50);
        }
        else {
            billAmount = (100 * 1.50) +
                         (100 * 2.50) +
                         (100 * 3.50) +
                         ((units - 300) * 5.00);
        }
    }

    // Display bill details
    void displayBill() {
        System.out.println("\n----- ELECTRICITY BILL -----");
        System.out.println("Consumer ID: " + consumerId);
        System.out.println("Consumer Name: " + name);
        System.out.println("Units Consumed: " + units);
        System.out.println("Total Bill: Rs. " + billAmount);
    }
}

public class ElectricityBillManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Consumer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Consumer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid units!");
        } else {
            ElectricityBill bill =
                new ElectricityBill(id, name, units);

            bill.calculateBill();
            bill.displayBill();
        }

        sc.close();
    }
}
