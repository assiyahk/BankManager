// Classe enfant : compte courant, hérite de BankAccount
public class CheckingAccount extends BankAccount {

    // Attribut supplémentaire : limite de découvert
    private double limit;

    public CheckingAccount() {
    }

    public double getLimit() {
        return limit;
    }

    public void setLimit(double limit) {
        this.limit = limit;
    }
}