// Classe enfant : certificat de dépôt, hérite de BankAccount
public class COD extends BankAccount {

    // Attribut supplémentaire : durée en mois
    private int duration;

    public COD() {
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}