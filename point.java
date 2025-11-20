public class Point {
    private int x;
    private int y;

    // Constructeur sans argument → crée (0,0)
    public Point() {
        this(0, 0); // chaînage vers l'autre constructeur
    }

    // Constructeur avec arguments
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Méthode pour déplacer le point
    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    // Méthode pour afficher les coordonnées
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
public class Main {
    public static void main(String[] args) {

        // Création d'un point (0,0)
        Point p = new Point();

        // Déplacement du point
        p.translate(5, -2);

        // Affichage des coordonnées
        System.out.println("Nouvelles coordonnées : " + p);
    }
}

