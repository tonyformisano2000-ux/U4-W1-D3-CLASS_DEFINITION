package es1;

public class Rettangolo {
//attributi
   private double h;
    private double base;
//    costruttori
    public Rettangolo (double h, double base){
        this.h=h;
        this.base=base;

    }

    @Override
    public String toString() {
        return  "h=" + h +
                ", base=" + base;
    }
    //    metodi
    public double getRectangleA(){
        double Area=this.h*this.base;
        return Area;
    }
    public double getRectangleP(){
        double Perimeter=(this.h*2) + (this.base*2);

        return Perimeter;
    }
    public static void stampaRettangolo (Rettangolo r1){
        System.out.println("Questa è l'area: "+ r1.getRectangleA() + " Questo è il Perimetro: "+ r1.getRectangleP());
    }
public static void  stampaDueRettangoli(Rettangolo r1, Rettangolo r2){
    double AreaSum= r1.getRectangleA()+r2.getRectangleA();
    System.out.println("ecco l'area ed il perimetro dei rettangoli: "+ " 1) "+ r1.getRectangleA() +" , "+ r1.getRectangleP() + "   2) "+ r2.getRectangleA()+" , "+ r2.getRectangleP()+ " La somma delle due aree è: "+ AreaSum);

}
}
