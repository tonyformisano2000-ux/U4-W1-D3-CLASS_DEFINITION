package es1;

public class Main {
    static void main() {
        Rettangolo rettangolo1= new Rettangolo(2,6);
        System.out.println("le dimensioni del rettangolo: "+rettangolo1);
        System.out.println("l'aria del rettangolo :"+rettangolo1.getRectangleA());
        System.out.println("il perimetro del rettangolo: "+rettangolo1.getRectangleP());

Rettangolo rettangolo2= new Rettangolo(3, 8);
Rettangolo.stampaRettangolo(rettangolo2);
Rettangolo.stampaDueRettangoli(rettangolo1, rettangolo2);
    }
}
