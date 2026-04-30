package online.fardeenkhan.store;

import org.springframework.stereotype.Service;

@Service
public class PayPalPaymentService implements PaymentService {

    @Override
    public void processPayments(double amt) {
        System.out.println("PAYPAL");
        System.out.println("Amount Payed: "+amt);
    }
    
}
