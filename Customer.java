// Musteri verilerini ve iliskili banka hesabini yoneten sinif
public class Customer {
    private String name;
    private BankAccount account;
    public Customer(String name, BankAccount account) {
        this.name = name;
        this.account = account;
    }
    // Musteri ozet bilgisini konsola yazdirir
    public void displayCustomerInfo() {
        System.out.println("Musteri: " + this.name + " | Hesap No: " + this.account.getAccountNumber() + " | Bakiye: " + this.account.getBalance() + " TL");
    }
    public BankAccount getAccount() {
        return this.account;
    }
}