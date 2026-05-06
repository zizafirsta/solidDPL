
// 1. [SOLID: Interface] Kita buat kontrak umum untuk semua jenis pembayaran
interface PaymentMethod {
    void process(int amount);
}

// 2. [SOLID: Extension] Setiap metode pembayaran memiliki kelasnya sendiri
// Jika ingin tambah metode baru (misal: Gopay), kita cukup buat class baru tanpa menyentuh kode lama
class CreditCardPayment implements PaymentMethod {
    @Override
    public void process(int amount) {
        System.out.println("Processing credit card payment of amount: " + amount);
    }
}

class PayPalPayment implements PaymentMethod {
    @Override
    public void process(int amount) {
        System.out.println("Processing PayPal payment of amount: " + amount);
    }
}

class BitcoinPayment implements PaymentMethod {
    @Override
    public void process(int amount) {
        System.out.println("Processing Bitcoin payment of amount: " + amount);
    }
}

// Contoh penambahan metode baru tanpa mengubah logika inti
class GopayPayment implements PaymentMethod {
    @Override
    public void process(int amount) {
        System.out.println("Processing Gopay payment of amount: " + amount);
    }
}

// 3. [SOLID: Closed for Modification] Class utama sekarang tidak perlu if-else
public class kodeawal {

    // Method ini sekarang sudah SOLID. 
    // Ia tidak peduli jenis pembayarannya apa, selama ada kontrak 'PaymentMethod'
    public void processPayment(PaymentMethod method, int amount) {
        method.process(amount);
    }

    public static void main(String[] args) {
        kodeawal processor = new kodeawal();

        System.out.println("=== Simulasi Pembayaran (Sudah SOLID) ===");
        
        // Pemanggilan kode menjadi lebih clean dan berbasis objek
        processor.processPayment(new CreditCardPayment(), 100000);
        processor.processPayment(new PayPalPayment(), 250000);
        processor.processPayment(new BitcoinPayment(), 500000);
        
        // Menambah Gopay jadi sangat mudah
        processor.processPayment(new GopayPayment(), 50000);
    }
}