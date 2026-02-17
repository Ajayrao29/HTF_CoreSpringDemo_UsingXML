package org.example;

public class ExpenseTracker {
    PaymentService ps;
    MessageTracker messageTracker;

    public ExpenseTracker(PaymentService ps) {
        this.ps = ps;
    }

    public ExpenseTracker() {
    }

    public PaymentService getPs() {
        return ps;
    }

    public void setPs(PaymentService ps) {
        this.ps = ps;
    }

    public void setMessageTracker(MessageTracker messageTracker) {
        this.messageTracker = messageTracker;
    }

    public void payRent(double amount){
        if (ps == null) throw new IllegalStateException("PaymentService not initialized");
        System.out.println("Paying rent of Rs."+amount);
        ps.makePayment(amount);
        if (messageTracker != null) messageTracker.sendMessage("Rent payment of Rs."+amount+" completed successfully!");
    }

    public void rechargeBill(double amount){
        if (ps == null) throw new IllegalStateException("PaymentService not initialized");
        System.out.println("Recharging bill of Rs."+amount);
        ps.makePayment(amount);
        if (messageTracker != null) messageTracker.sendMessage("Recharge of Rs."+amount+" completed successfully!");
    }

    public void electricityBill(double amount){
        if (ps == null) throw new IllegalStateException("PaymentService not initialized");
        System.out.println("Paying electricity bill of Rs."+amount);
        ps.makePayment(amount);
        if (messageTracker != null) messageTracker.sendMessage("Electricity bill payment of Rs."+amount+" completed successfully!");
    }
}
