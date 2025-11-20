 public  class Rectangle{
    public double width;
    public double height;
 }
 public class Main{
    public static void Main(String[]args){
       Rectangle r1=new Rectangle();
       r1.width=3.0;
       r1.height=4.0;
       Rectangle r2= new Rectangle();
       r2.width=5.0;
       r2.height=2.0;
       System.out.println("Aire r1 = " +(r1.width * r1.height));
       System.out.println("Aire r2 =" +(r2.width * r2.height));

    }

 }