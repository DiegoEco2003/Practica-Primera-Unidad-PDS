package Strategy;

public class FixedAmountDiscountStrategy implements DiscountStrategy {
    private double amount;
    private double calculatedPercentage = 0.0;

    public FixedAmountDiscountStrategy(double amount) {
        this.amount = amount;
    }

    @Override
    public double applyDiscount(double total) {
        if (total > 0) {

            this.calculatedPercentage = (this.amount * 100) / total;
        }
        return Math.max(0, total - this.amount);
    }

    @Override
    public double getPercentage() {
        return this.calculatedPercentage;
    }
}
