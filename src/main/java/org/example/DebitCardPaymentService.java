package org.example;

public class DebitCardPaymentService implements PaymentService {
    @Override
    public void makePayment(double amount){
        System.out.println("Payment done of Rs:"+amount +" using Debit Card");
    }
}
