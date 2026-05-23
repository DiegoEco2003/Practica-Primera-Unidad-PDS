package Strategy;

public class PercentageDiscountStrategy implements DiscountStrategy {
    private double percentage;

    public PercentageDiscountStrategy(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double total) {
        return total - (total * (this.percentage / 100));
    }

    @Override
    public double getPercentage() {
        return this.percentage;
    }
}
