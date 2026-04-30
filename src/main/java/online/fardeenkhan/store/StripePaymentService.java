package online.fardeenkhan.store;

public class StripePaymentService implements PaymentService {
    @Override
    public void processPayments(double amt)
    {
        System.out.println("STRIPE");
        System.out.println("Amount Payed "+amt);
    }
}
