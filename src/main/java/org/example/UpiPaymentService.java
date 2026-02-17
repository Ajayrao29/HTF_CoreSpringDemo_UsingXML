package org.example;

public class UpiPaymentService implements PaymentService {
    @Override
    public void makePayment(double amount){
        System.out.println("Payment done of Rs:"+amount +" " + "using upi");
    }
}
