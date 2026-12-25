import java.util.Locale;

interface Payment {
    void pay(double amount);
}

class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.printf(Locale.ROOT, "Cash payment: %.2f ETB%n", amount);
    }
}

class MobilePayment implements Payment {
    public void pay(double amount) {
        System.out.printf(Locale.ROOT, "Mobile payment: %.2f ETB%n", amount);
    }
}

class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.printf(Locale.ROOT, "Card payment: %.2f ETB%n", amount);
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Payment payment = new CashPayment();
        payment.pay(250);

        payment = new MobilePayment();
        payment.pay(250);

        payment = new CardPayment();
        payment.pay(250);
    }
}
