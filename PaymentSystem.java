public class PaymentSystem {
    public static void main(String[] args) {
        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        IPaymentProcessor stripe = new StripePaymentAdapter(new StripePaymentService());
        IPaymentProcessor qiwi = new QiwiPaymentAdapter(new QiwiPaymentService());

        System.out.println("Payment via PayPal");
        paypal.processPayment(1000.0);

        System.out.println("\n Payment via Stripe");
        stripe.processPayment(2000.0);

        System.out.println("\nPayment via QIWI");
        qiwi.processPayment(1500.0);
    }
}