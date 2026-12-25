interface Payment {
    void pay(double amount);
}

class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Cash payment: " + amount + " ETB");
    }
}

class MobilePayment implements Payment {
    public void pay(double amount) {
        System.out.println("Mobile payment: " + amount + " ETB");
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Card payment: " + amount + " ETB");
    }
}

public class PaymentDemo {
    public static void main(String args[]) {
        Payment payment = new CashPayment();
        payment.pay(250);

        payment = new MobilePayment();
        payment.pay(250);

        payment = new CardPayment();
        payment.pay(250);
    }
}
