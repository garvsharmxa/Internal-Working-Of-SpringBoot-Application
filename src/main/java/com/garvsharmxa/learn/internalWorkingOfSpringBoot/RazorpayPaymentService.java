package com.garvsharmxa.learn.internalWorkingOfSpringBoot;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@ConditionalOnProperty(name="payment.provider",havingValue = "Razorpay")
@Component
public class RazorpayPaymentService implements PaymentService {

    public String pay(){
        String payment = "Razorpay";
        System.out.println("Paying form..." +payment);
        return payment;
    }
}
