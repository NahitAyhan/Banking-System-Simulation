// Konsol uygulamasinin ana calisma mantigini iceren test sinifi
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Bankacilik Sistemi Simulasyonu Baslatiliyor ---");
        // Nesne yonelimli programlama (OOP) prensipleriyle ornek verilerin olusturulmasi
        BankAccount account1 = new BankAccount("TR987654321", 2000.0);
        Customer customer1 = new Customer("Nahit ", account1);
        customer1.displayCustomerInfo();
        // Temel operasyonlarin (para yatirma ve cekme) test edilmesi
        customer1.getAccount().deposit(800.0);
        customer1.getAccount().withdraw(450.0);
        customer1.getAccount().withdraw(5000.0); // Yetersiz bakiye senaryosu testi
        customer1.displayCustomerInfo();
        System.out.println("--- Simulasyon Basariyla Sonlandirildi ---");
    }
}