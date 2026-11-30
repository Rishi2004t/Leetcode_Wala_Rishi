import java.util.HashMap;

class Cashier {

    HashMap<Integer, Integer> map;
    int n;
    int discount;
    int customerCount;

    public Cashier(int n, int discount,
                   int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;
        this.customerCount = 0;

        map = new HashMap<>();

        // Store product ID and price
        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        customerCount++;

        double bill = 0;

        // Calculate original bill
        for (int i = 0; i < product.length; i++) {

            int price = map.get(product[i]);

            bill += (double) price * amount[i];
        }

        // Apply discount on every nth customer
        if (customerCount % n == 0) {

            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}