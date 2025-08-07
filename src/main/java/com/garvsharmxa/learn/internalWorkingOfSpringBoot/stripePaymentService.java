package com.garvsharmxa.learn.internalWorkingOfSpringBoot;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@ConditionalOnProperty(name="payment.provider",havingValue = "Stripe")
@Component
public class stripePaymentService implements PaymentService {
   public String pay(){
     String  payment = "Stripe Payment";
       System.out.println("Paying form..." +payment);
       return payment;
   }
}
