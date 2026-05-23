# Proyecto Tienda Virtual - Implementación de Patrones de Diseño

Este proyecto consiste en una aplicación modular de consola desarrollada en **Java** que simula el ciclo de checkout de una tienda virtual. El diseño de la aplicación se enfoca en resolver el acoplamiento clásico entre la lógica de negocio y las dependencias del sistema mediante buenas prácticas arquitectónicas.

---

## 1. Descripción del Problema Abordado

En el desarrollo de una tienda virtual tradicional, el proceso de confirmación de una compra suele sufrir de un alto acoplamiento (*Tight Coupling*). Si la lógica central de la orden se encarga directamente de calcular los descuentos, procesar transacciones bancarias y enviar alertas al cliente, el sistema se vuelve rígido y difícil de mantener.

Los problemas específicos abordados en esta solución son:
* **Rigidez Comercial:** La dificultad de cambiar o agregar nuevas reglas de descuento (porcentaje, monto fijo, cupones) sin modificar el código de procesamiento de la orden.
* **Incompatibilidad de Plataformas de Pago:** La necesidad de integrar pasarelas de pago externas de terceros (como PayPal) cuyas firmas de métodos no coinciden con las interfaces nativas de nuestra aplicación (`PaymentProcessor`).
* **Efectos Secundarios Acoplados:** La dependencia directa del flujo de pago con subtareas secundarias obligatorias (como actualizar el stock en el almacén, enviar correos de confirmación al cliente y alertar al administrador), lo que genera un código difícil de probar por separado.

---

## 2. Explicación Breve de los Patrones en el Contexto de la Tienda

Para solucionar las problemáticas anteriores de forma limpia, se implementaron tres patrones de diseño fundamentales:

### A. Patrón Strategy (Comportamiento)
* **Contexto en la tienda:** Se utiliza para aislar y encapsular los diferentes tipos de algoritmos de descuento comerciales (`NoDiscountStrategy`, `PercentageDiscountStrategy`, `FixedAmountDiscountStrategy`).
* **Solución:** El servicio de órdenes (`OrderService`) no sabe cómo se calcula el descuento; solo interactúa con la interfaz abstracta `DiscountStrategy`. Esto permite cambiar las promociones de la tienda en caliente desde la clase `Main` con un solo método `.setDiscountStrategy()`.

### B. Patrón Adapter (Estructura)
* **Contexto en la tienda:** Se utiliza para conectar la pasarela externa e incompatible de un tercero (`ExternalPayPalService`) a nuestro flujo estandarizado de pagos nativos.
* **Solución:** La clase `PayPalAdapter` actúa como un puente intermedio. Implementa la interfaz local `PaymentProcessor` y, por dentro, traduce la llamada redirigiéndola hacia el método nativo del API de PayPal (`makePayment`), permitiendo que conviva limpiamente con los procesadores nativos de la tienda (`YapePaymentProcessor` y `CreditCardPaymentProcessor`).

### C. Patrón Observer (Comportamiento)
* **Contexto en la tienda:** Se utiliza para desacoplar por completo las acciones posteriores que ocurren inmediatamente después de que el pago es procesado de forma exitosa.
* **Solución:** El servicio actúa como el sujeto observable. Las clases `EmailNotificationObserver`, `InventoryObserver` y `AdminNotificationObserver` se suscriben a él. Cuando la compra se confirma, el sistema les notifica de manera automática sin que el procesador de pagos tenga conocimiento de su existencia.

---

## 3. Ejemplo de Salida en Consola
El flujo principal implementado en el archivo `Main.java` orquesta la ejecución dividiendo el ciclo de vida del checkout en secciones independientes y ordenadas mediante marcadores, procesando un caso de prueba real con **4 productos** y una estrategia de **descuento del 15%**:

```text
~~~ Compras ~~~
Añadiendo: Laptop Gamer Asus - S/ 4500.0 al carrito
Añadiendo: Mouse Óptico Ergonómico - S/ 120.0 al carrito
Añadiendo: Teclado mecánico RGB - S/ 380.0 al carrito
Añadiendo: Pad Base - S/ 100.0 al carrito
Total de productos en el carrito: 4
Precio total: S/ 5100.0

~~~ Aplicando descuento existente ~~~
Descuento del: 15.0%

~~~ Procesando pago con Yape ~~~
Compra confirmada por S/ 4335.0
Pago realizado con Yape exitosamente: S/ 4335.0
Generando código de validación QR dinámico...

~~~ Notificaciones ~~~
Enviando correo al cliente...
Actualizando inventario...
Notificando al administrador...

Process finished with exit code 0
```

## 4. 📂 Árbol de Directorios del Proyecto

```text
virtual-store/
├── README.md
└── src/
    ├── Main.java
    ├── model/
    │   ├── Product.java
    │   └── Cart.java
    ├── strategy/
    │   ├── DiscountStrategy.java
    │   ├── NoDiscountStrategy.java
    │   ├── PercentageDiscountStrategy.java
    │   └── FixedAmountDiscountStrategy.java
    ├── adapter/
    │   ├── PaymentProcessor.java
    │   ├── ExternalPayPalService.java
    │   ├── PayPalAdapter.java
    │   ├── CreditCardPaymentProcessor.java
    │   └── YapePaymentProcessor.java
    ├── observer/
    │   ├── OrderObserver.java
    │   ├── EmailNotificationObserver.java
    │   ├── InventoryObserver.java
    │   └── AdminNotificationObserver.java
    └── service/
        └── OrderService.java
```