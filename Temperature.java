public class Temperature {
    private double value; // en °C

    // Constructeur avec validation
    public Temperature(double value) {
        if (value < -273.15) {
            throw new IllegalArgumentException("Température inférieure au zéro absolu !");
        }
        this.value = value;
    }

    // Getter
    public double getValue() {
        return value;
    }

    // Setter avec validation
    public void setValue(double value) {
        if (value < -273.15) {
            throw new IllegalArgumentException("Température inférieure au zéro absolu !");
        }
        this.value = value;
    }
}
public class Main {
    public static void main(String[] args) {

        // Température valide
        Temperature t1 = new Temperature(20.0);
        System.out.println("Température valide : " + t1.getValue() + " °C");

        // Température invalide : devrait lancer une exception
        try {
            Temperature t2 = new Temperature(-300.0);
            System.out.println(t2.getValue());
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur capturée : " + e.getMessage());
        }

        // Test du setter avec valeur invalide
        try {
            t1.setValue(-500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur dans le setter : " + e.getMessage());
        }
    }
}

