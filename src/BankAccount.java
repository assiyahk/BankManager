// Classe parente : compte bancaire de base
public class BankAccount {

    // Attributs communs à tous les comptes
    private String account; // numéro de compte
    private double balance; // solde

    // Constructeur par défaut
    public BankAccount() {
    }

    // Getters et Setters
    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}