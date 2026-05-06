public class kodeawal {

    public void processPayment(String paymentMethod, int amount) {
        if (paymentMethod.equalsIgnoreCase("CreditCard")) {
            System.out.println("Processing credit card payment of amount: " + amount);
        } else if (paymentMethod.equalsIgnoreCase("PayPal")) {
            System.out.println("Processing PayPal payment of amount: " + amount);
        } else if (paymentMethod.equalsIgnoreCase("bitcoin")) {
            System.out.println("Processing Bitcoin payment of amount: " + amount);
        } else {
            System.out.println("Error: Metode pembayaran '" + paymentMethod + "' tidak didukung!");
        }
    }

    public static void main(String[] args) {
        kodeawal processor = new kodeawal();

        System.out.println("=== Simulasi Pembayaran (Kode Awal) ===");
        
        processor.processPayment("CreditCard", 100000);
        processor.processPayment("PayPal", 250000);
        processor.processPayment("bitcoin", 500000);

        processor.processPayment("Gopay", 50000); 
    }
}