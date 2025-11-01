// АДАПТЕР ПАТТЕРНІ
interface IPaymentProcessor {
    void processPayment(double amount);
}
class PayPalPaymentProcessor implements IPaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of " + amount + " ₸...");
        System.out.println("Payment completed via PayPal.");
    }
}
// 3. Сторонний Stripe сервисі
class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Processing Stripe transaction for " + totalAmount + " ₸...");
        System.out.println("Payment completed via Stripe.");
    }
}
class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripeService;

    public StripePaymentAdapter(StripePaymentService stripeService) {
        this.stripeService = stripeService;
    }

    public void processPayment(double amount) {
        stripeService.makeTransaction(amount);
    }
}
class QiwiPaymentService {
    public void sendPayment(double sum) {
        System.out.println("Sending payment of " + sum + " ₸ via QIWI...");
        System.out.println("Payment completed via QIWI.");
    }
}
class QiwiPaymentAdapter implements IPaymentProcessor {
    private QiwiPaymentService qiwiService;

    public QiwiPaymentAdapter(QiwiPaymentService qiwiService) {
        this.qiwiService = qiwiService;
    }

    public void processPayment(double amount) {
        qiwiService.sendPayment(amount);
    }
}


