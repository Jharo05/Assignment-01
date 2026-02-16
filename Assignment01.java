public class Assignment01 {

    public static void printInventory(String[] names, double[] prices, int[] stocks) {
        for (int i = 0; i < 10; i++) {
            if (names[i] != null) {
                System.out.println(names[i] + "," + prices[i] + " " + stocks[i]);
            }
        }
    }

    public static void main(String[] args) {



    }
}


