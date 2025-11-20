public class User {
    private String username;
    private String email;

    // Constructeur
    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    // toString()
    @Override
    public String toString() {
        return "User{username='" + username + "', email='" + email + "'}";
    }
}
public class Main {
    public static void main(String[] args) {

        // Création de deux utilisateurs
        User u1 = new User("bob", "bob@example.com");
        User u2 = new User("alice", "alice@example.com");

        System.out.println(u1);
        System.out.println(u2);

        // Affectation de référence
        u2 = u1;

        // Comparaison des références
        System.out.println(u1 == u2);  // affichera true
    }
}

