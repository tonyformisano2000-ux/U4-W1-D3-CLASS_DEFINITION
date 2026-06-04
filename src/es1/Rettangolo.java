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
    public void stampaRettangolo (){
        System.out.println("Questa è l'area: "+ getRectangleA() + " Questo è il Perimetro: "+ getRectangleP());
    }
public void stampaDueRettangoli(double h1, double base1){
        double Perimeter1=(h1*2) + (base1*2);
    double Perimeter2=(this.h*2) + (this.base*2);
    double Area1=h1*base1;
    double Area2=this.h*this.base;
    double AreaSum= Area1+Area2;
    System.out.println("ecco l'area ed il perimetro dei rettangoli: "+ " 1) "+ Area1 +" , "+ Perimeter1 + "   2) "+ Area2+" , "+ Perimeter2+ " La somma delle due aree è: "+ AreaSum);

}
}
