package Strategy;

public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double applyDiscount(double total) {
        return total;
    }

    @Override
    public double getPercentage() {
        return 0.0; // 0% de descuento
    }
}
