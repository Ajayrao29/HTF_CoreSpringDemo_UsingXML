package org.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
             Scanner sc = new Scanner(System.in)) {
            ExpenseTracker expenseTracker = (ExpenseTracker) context.getBean("expTracker");
            
            while (true) {
                System.out.println("\nSelect Payment Method:\n1. UPI\n2. Credit Card\n3. Debit Card");
                System.out.print("Choose payment method: ");
                int paymentChoice = sc.nextInt();

                switch (paymentChoice) {
                    case 1:
                        expenseTracker.setPs((PaymentService) context.getBean("upi"));
                        break;
                    case 2:
                        expenseTracker.setPs((PaymentService) context.getBean("creditCard"));
                        break;
                    case 3:
                        expenseTracker.setPs((PaymentService) context.getBean("debitCard"));
                        break;
                    default:
                        System.out.println("Invalid payment method");
                        continue;
                }

                System.out.println("\n1. Pay Rent\n2. Recharge Bill\n3. Electricity Bill\n4. Exit");
                System.out.print("Choose option: ");
                int choice = sc.nextInt();
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter rent amount: ");
                        expenseTracker.payRent(sc.nextDouble());
                        break;
                    case 2:
                        System.out.print("Enter recharge amount: ");
                        expenseTracker.rechargeBill(sc.nextDouble());
                        break;
                    case 3:
                        System.out.print("Enter electricity bill amount: ");
                        expenseTracker.electricityBill(sc.nextDouble());
                        break;
                    case 4:
                        return;
                    default:
                        System.out.println("Invalid option");
                }
            }
        }
    }
}


