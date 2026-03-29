// Banka hesabi islemlerini kapsulleyen (encapsulation) temel sinif
public class BankAccount {
    private String accountNumber;
    private double balance;
    // Kurucu metod (Constructor) ile hesabin baslangic degerleri atanir
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    // Hesaba para yatirma islemi
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println(amount + " TL yatirildi. Guncel bakiye: " + this.balance + " TL");
        } else {
            System.out.println("Hata: Gecersiz yatirma tutari.");
        }
    }
    // Hesaptan para cekme islemi ve bakiye kontrolu
    public void withdraw(double amount) {
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
            System.out.println(amount + " TL cekildi. Kalan bakiye: " + this.balance + " TL");
        } else {
            System.out.println("Hata: Yetersiz bakiye veya gecersiz islem.");
        }
    }
    // Kapsulleme geregi bakiyeye erisim icin getter metodu
    public double getBalance() {
        return this.balance;
    }
    public String getAccountNumber() {
        return this.accountNumber;
    }
}