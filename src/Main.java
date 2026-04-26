public class Main {
    public static void main(String[] args) {

        // Instance de CheckingAccount (compte courant)
        CheckingAccount checking = new CheckingAccount();
        checking.setAccount("CC-001");
        checking.setBalance(1500.0);
        checking.setLimit(500.0);
        System.out.println("=== Compte Courant ===");
        System.out.println("Numéro : " + checking.getAccount());
        System.out.println("Solde : " + checking.getBalance() + " €");
        System.out.println("Limite : " + checking.getLimit() + " €");

        // Instance de SavingsAccount (compte épargne)
        SavingsAccount savings = new SavingsAccount();
        savings.setAccount("CE-002");
        savings.setBalance(5000.0);
        savings.setInterestRate(3.5);
        System.out.println("\n=== Compte Épargne ===");
        System.out.println("Numéro : " + savings.getAccount());
        System.out.println("Solde : " + savings.getBalance() + " €");
        System.out.println("Taux d'intérêt : " + savings.getInterestRate() + " %");

        // Instance de COD (certificat de dépôt)
        COD cod = new COD();
        cod.setAccount("CD-003");
        cod.setBalance(10000.0);
        cod.setDuration(12);
        System.out.println("\n=== Certificat de Dépôt ===");
        System.out.println("Numéro : " + cod.getAccount());
        System.out.println("Solde : " + cod.getBalance() + " €");
        System.out.println("Durée : " + cod.getDuration() + " mois");
    }
}