class Cashier {
    private int n;
    private int discount;
    private int count = 0;
    private int[] price;
    private int[] product;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.product = products;
        this.price = prices;
    }

    public double getBill(int[] product, int[] amount) {
        count++;

        double total = 0;

        for (int i = 0; i < product.length; i++) {
            for (int j = 0; j < this.product.length; j++) {
                if (product[i] == this.product[j]) {
                    total += this.price[j] * amount[i];
                    break;
                }
            }
        }

        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */