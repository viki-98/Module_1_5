package patterns.behavioral.strategy;

public class Main {
    public static void main(String[] args) {

        PaymentService paymentService = new PaymentService();

        paymentService.setStrategy(new PaymentByCreditCard());
        paymentService.processOrder(100);

        System.out.println("==========================================");

        paymentService.setStrategy(new PaymentByPayPal());
        paymentService.processOrder(100);

    }
}
