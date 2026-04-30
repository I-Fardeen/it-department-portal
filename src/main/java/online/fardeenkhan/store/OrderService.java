package online.fardeenkhan.store;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private PaymentService ps1;
    // public void setPaymentService(PaymentService ps1)
    // {
    //     this.ps1 = ps1;
    // }
    @Autowired
    public OrderService(PaymentService ps1){
            this.ps1 = ps1;
        }
    public void placeOrder()
    {
        ps1.processPayments(2500.45);
    }
}
