package Adapter;

public class YapePaymentProcessor implements PaymentProcessor {
    @Override
    public void pay(double amount) {
        System.out.println("Pago realizado con Yape exitosamente: S/ " + amount);
        System.out.println("Generando código de validación QR dinámico...");
    }
}
