class Cashier {
    private final int n;
    private final int discount;
    private final int[] priceOf = new int[201]; // product IDs are in [1, 200]
    private int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            priceOf[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        long subtotal = 0;
        for (int i = 0; i < product.length; i++) {
            subtotal += (long) priceOf[product[i]] * amount[i];
        }
        if (count % n == 0) {
            return subtotal * (100 - discount) / 100.0;
        }
        return (double) subtotal;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */