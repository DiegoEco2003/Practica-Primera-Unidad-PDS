package Strategy;

public interface DiscountStrategy {
    double applyDiscount(double total);
    double getPercentage();
}