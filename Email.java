
public final class Email {

    private final String value;

    // Constructeur avec validation
    public Email(String value) {
        if (value == null) {
            throw new IllegalArgumentException("L'email ne peut pas être null.");
        }
        if (!value.contains("@")) {
            throw new IllegalArgumentException("Email invalide : il doit contenir '@'.");
        }

        this.value = value;
    }

    // Accesseur
    public String getValue() {
        return value;
    }

    // Variante : toString() retourne directement l'email
    @Override
    public String toString() {
        return value;
    }
}
public class Main {
    public static void main(String[] args) {

        // Email valide
        Email e1 = new Email("bob@example.com");
        System.out.println("Email valide : " + e1);

        // Email invalide : manque @
        try {
            Email e2 = new Email("bob.example.com");
        } catch (IllegalArgumentException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }

        // Email invalide : null
        try {
            Email e3 = new Email(null);
        } catch (IllegalArgumentException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }
    }
}
