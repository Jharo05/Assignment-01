/**
 * Provides utility method for printing items in the inventory system.
 * <p>
 * This class prints the inventory items with their names, prices, and stock quantities.
 *
 * @author Jerardo Jose Haro
 * @course CS3354
 * @assignment Assignment 1
 */

public class Assignment01_Print {


    /**
     * Prints the inventory items with their names, prices, and stock quantities.
     * @param names
     * @param prices
     * @param stocks
     */
    public static void printInventory(String[] names, double[] prices, int[] stocks) {
        for (int i = 0; i < names.length; i++) {
            if (names[i] != null) {
                System.out.println(
                        "Item:" + names[i] + ", Price: " + prices[i] + ", Stock: " + stocks[i]);
            }
        }
    }
}


