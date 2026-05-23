package Service;

import Adapter.PaymentProcessor;
import Strategy.DiscountStrategy;
import Model.Cart;
import Observer.OrderObserver;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private List<OrderObserver> observers = new ArrayList<>();
    private DiscountStrategy discountStrategy;

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public DiscountStrategy getDiscountStrategy() {
        return this.discountStrategy;
    }

    public void addObserver(OrderObserver observer) {
        this.observers.add(observer);
    }

    public void processOrder(Cart cart, PaymentProcessor paymentProcessor) {
        double originalTotal = cart.calculateTotal();
        double finalTotal = discountStrategy.applyDiscount(originalTotal);

        System.out.println("Compra confirmada por S/ " + finalTotal);
        paymentProcessor.pay(finalTotal);
    }

    public void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(message);
        }
    }
}