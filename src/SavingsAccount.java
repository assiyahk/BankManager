// Classe enfant : compte épargne, hérite de BankAccount
public class SavingsAccount extends BankAccount {

    // Attribut supplémentaire : taux d'intérêt
    private double interestRate;

    public SavingsAccount() {
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}