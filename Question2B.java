class Payment {

    public void info() { 
        System.out.println("Proses pembayaran...");
     }

    public void info(String type) {
        System.out.println("Proses pembayaran via: " + type);
    }

    public void pay(double amount) {
        System.out.println("Membayar sebesar: " + amount);
    }
}

class CashPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Membayar Tunai: Rp" + amount + " (Berikan uang pas)");
    }
}

class EWalletPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Membayar via E-Wallet: Rp" + amount + " (Saldo dipotong otomatis)");
    }
}

public class Question2B {
    public static void main(String[] args) {
        Payment p1 = new CashPayment();
        Payment p2 = new EWalletPayment();

        p1.info("TUNAI");
        p1.pay(50000); 

        p2.info("GOPAY");
        p2.pay(75000); 
    }
}