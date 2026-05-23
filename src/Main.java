import Adapter.*;
import Strategy.*;
import Model.*;
import Observer.*;
import Service.OrderService;

public class Main {
    public static void main(String[] args) {
        // 1. Crear productos
        System.out.println("~~~ Compras ~~~");
        Product P1 = new Product("Laptop Gamer Asus", 4500.00);
        Product P2 = new Product("Mouse Óptico Ergonómico", 120.00);
        Product P3 = new Product("Teclado mecánico RGB", 380.00);
        Product P4 = new Product("Pad Base", 100.00);

        // 2. Agregar productos al carrito
        Cart cart = new Cart();
        cart.addProduct(P1);
        cart.addProduct(P2);
        cart.addProduct(P3);
        cart.addProduct(P4);
        System.out.println("Total de productos en el carrito: " + cart.getProducts().size());
        System.out.println("Precio total: S/ " + cart.calculateTotal());

        // Inicializar el servicio de orden y registrar los observadores
        OrderService orderService = new OrderService();
        orderService.addObserver(new EmailNotificationObserver());
        orderService.addObserver(new InventoryObserver());
        orderService.addObserver(new AdminNotificationObserver());

        // 3. Aplicar estrategia de descuento (Descuento del: 15%)
        System.out.println("\n~~~ Aplicando descuento existente ~~~");
        orderService.setDiscountStrategy(new PercentageDiscountStrategy(15.00));
        System.out.println("Descuento del: " + orderService.getDiscountStrategy().getPercentage() + "%");

        // 4. Procesar pago usando Adapter (Yape)
        System.out.println("\n~~~ Procesando pago con Yape ~~~");
        PaymentProcessor yapeProcessor = new YapePaymentProcessor();

        // 5. Confirmar orden
        orderService.processOrder(cart, yapeProcessor);

        // 6. Notificar observadores
        System.out.println("\n~~~ Notificaciones ~~~");
        orderService.notifyObservers("Pedido procesado con éxito");
    }
}
