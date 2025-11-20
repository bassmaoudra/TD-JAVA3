public class RectangleDouble {
    private double width;   
    private double height;  

   
    public double getWidth() {
        return width;
    }

    
    public double getHeight() {
        return height;
    }

  
    public void setWidth(double w) {
        if (w < 0) {
            throw new IllegalArgumentException("La largeur ne peut pas être négative !");
        }
        this.width = w;
    }

 
    public void setHeight(double h) {
        if (h < 0) {
            throw new IllegalArgumentException("La hauteur ne peut pas être négative !");
        }
        this.height = h;
    }

   
    public double area() {
        return width * height;
    }
}
public class Main {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        r1.setWidth(5.0);
        r1.setHeight(3.0);

        Rectangle r2 = new Rectangle();
        r2.setWidth(10.0);
        r2.setHeight(2.5);

        System.out.println("Rectangle 1 : largeur = " + r1.getWidth() +
                           ", hauteur = " + r1.getHeight() +
                           ", aire = " + r1.area());

        System.out.println("Rectangle 2 : largeur = " + r2.getWidth() +
                           ", hauteur = " + r2.getHeight() +
                           ", aire = " + r2.area());
    }
}

