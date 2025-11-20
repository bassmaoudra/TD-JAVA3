public class BankAccount {

    private String iban;
    private long balanceInCents;

    
    public BankAccount(String iban, long initialBalanceInCents) {
        if (iban == null || iban.isBlank()) {
            throw new IllegalArgumentException("IBAN invalide !");
        }
        if (initialBalanceInCents < 0) {
            throw new IllegalArgumentException("Le solde initial ne peut pas être négatif !");
        }

        this.iban = iban;
        this.balanceInCents = initialBalanceInCents;
    }


    public void deposit(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du dépôt doit être positif !");
        }
        this.balanceInCents += amount;
    }

   
    public void withdraw(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant du retrait doit être positif !");
        }
        if (amount > this.balanceInCents) {
            throw new IllegalArgumentException("Solde insuffisant !");
        }
        this.balanceInCents -= amount;
    }

    
    public long getBalanceInCents() {
        return balanceInCents;
    }

  
    public String getFormattedBalance() {
        long euros = balanceInCents / 100;
        long cents = balanceInCents % 100;
        return String.format("%d.%02d EUR", euros, cents);
    }
}
public class Main {
    public static void main(String[] args) {

        
        BankAccount account = new BankAccount("MA123456789", 10000); // 100.00 EUR

        System.out.println("Solde initial : " + account.getFormattedBalance());

        
        account.deposit(2500); 
        System.out.println("Après dépôt : " + account.getFormattedBalance());


        account.withdraw(5000); 
        System.out.println("Après retrait : " + account.getFormattedBalance());

    
        try {
            account.withdraw(50000); 
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
