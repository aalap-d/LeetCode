import java.util.HashMap;
import java.util.Map;

class Cashier {
    private int n;
    private int d;
    private int c;
    private Map<Integer, Integer> m;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.d = discount;
        this.c = 0;
        this.m = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            m.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        c++;
        double s = 0;
        for (int i = 0; i < product.length; i++) {
            s += m.get(product[i]) * amount[i];
        }
        if (c % n == 0) {
            s *= (100.0 - d) / 100.0;
        }
        return s;
    }
}