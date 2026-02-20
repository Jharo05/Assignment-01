
import java.util.Scanner;



/**
 * Grocery Management System
 * <p>
 * This program allows the user to view and restock grocery items using arrays for item names,
 * prices, and stock counts.
 * 
 * <p>
 * The user can view the inventory by selecting option 1, which will display the item names, prices,
 * and stock counts. The user can restock an item by selecting option 2, which will prompt them to
 * enter the name of the item and the amount to restock. The program will continue to run until the
 * user selects option 3 to quit.
 * 
 *
 * @author Grant Hambric
 * @course CS3354
 * @assignment Assignment 1
 */


public class Assignment01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] itemNames = {"Milk", "Bread", "Eggs", "Rice", "Chicken", "Apples", "Bananas",
                "Cheese", "Pasta", "Orange Juice"};

        double[] itemPrices = {3.49, 2.99, 4.59, 8.99, 12.49, 1.99, 1.29, 5.49, 2.49, 3.99};
        int[] itemStocks = new int[10];

        while (true) {
            System.out.println("\n================ MENU ===========\n");
            System.out.println("1. View Inventory");
            System.out.println("\n2. Restock Item");
            System.out.println("\n3. Quit");
            System.out.println("\nEnter your choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Viewing inventory...");
                    Assignment01_Print.printInventory(itemNames, itemPrices, itemStocks);
                    break;
                case 2:
                    System.out.println("Restocking item...");
                    String target;
                    int amount;

                    scanner.nextLine();
                    System.out.println("Enter the name of the item to restock: ");
                    target = scanner.nextLine();
                    System.out.println("Enter the amount to restock: ");
                    amount = scanner.nextInt();
                    if (amount < 0) {
                        System.out.println("Invalid amount. Cannot Restock negative numbers.");
                        break;
                    }
                    Assignment01_Restock.restockItem(itemNames, itemStocks, target, amount);
                    break;
                case 3:
                    System.out.println("Quitting the program. Goodbye!");
                    scanner.close();
                    return; // Exit the program
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
