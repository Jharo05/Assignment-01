 /**
 * Provides utility method for restocking items in the inventory system.
 * <p>
 * This class searches for an item by name and increases its stock quantity
 * by a specified amount.
 *
 * @author Grant Hambric
 * @course CS3354
 * @assignment Assignment 1
 */


public class Assignment01_Restock {


       /**
     * Restocks an item in the inventory by increasing its stock amount.
     *
     * @param itemNames  an array containing the names of inventory items
     * @param itemStocks an array containing the stock quantities for each item
     * @param target     the name of the item to be restocked
     * @param amount     the amount to add to the item's stock
     */
    public static void restockItem(String[] itemNames, int[] itemStocks, String target, int amount) {
        for (int i = 0; i < itemNames.length; i++) {
            if (itemNames[i] != null && itemNames[i].equals(target)) {
                itemStocks[i] += amount;
                System.out.println("Item " + target + " restocked by " + amount);
                return;
            }
        }
        System.out.println("Item  not found.");
    }
}