package entities;

import java.util.Objects;

public class Circle { //    non si mette il main


    //    lista attributi
    public double radius;
    public double x;
    public double y;


    //lista costruttori, si distinguono perché non hanno tipo e si chiamano come la Class
    public Circle (double radius){
//radius=radius;  sarebbe logicamente giusto ma non distingue qual'è l0attributo e quale il parametro passato
        this.radius=radius;
    }
    public Circle(){ //Overload (si dicono così quando sono di più di una), se non vengono passate props il cerchio avrà misure di default
        x=0.0;
        y=0.0;
        radius=1.0;
    }


    //    lista Metodi
    public double getDiameter(){
        return radius*2;
    }

//    public double printDiameter(){
//        System.out.println(getDiameter());
//    }
//--------------------------------------------  STATIC ------------------------------------------------------
//    static significa che un attributo o un metodo 2
// ----------------------------------- DIFFERENZA TRA EQUAL, ==, OVERRIDE -----------------------------------
//    se io creo 2 oggetti "aldo1" e "aldo2" con gli stessi valori e li comparo con == o con equals la risposta sarà false
//    perché sebbene abbiano lo stesso contenuto i due oggetti sono locati in due celle di memoria separate
//    override sovrascrive questo comportamento di default confrontando il contenuto degli oggetti, che se contengono
//    gli stessi argomenti verranno fuori true.

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Circle circle = (Circle) o;
        return Double.compare(radius, circle.radius) == 0 && Double.compare(x, circle.x) == 0 && Double.compare(y, circle.y) == 0;
    }
//tasto destro > generate > hash and equals > elimina la hash part

//    ----------------------------------------------ENUM----------------------------------------------------
//    è un set di valori fissi, sono utili per definire dei valori che se fossero String darebbero troppa modificabilità
//    al programma; si crea un nuovo file enum poi si utilizza nel file direttamente

//    -------------------------------------------PUBLIC & PRIVATE ------------------------------------------
//    in un programma bisogna cercare di mettere quanto più cose in private, gli attributi vengono protetti da modifiche
//    esterne alla classe in cui vengono dichiarate; inoltre è possibile scegliere se un certo dato può essere solo letto
//    o scritto:
//    Attraverso i metodi GETTER e SETTER filtriamo tra i contenuti private quelli che possono esssere resi pubblici:
private void valoriPrivati(){
        String email;
        String pw;
        String role; // enum
}

//SETTER
//    public void setEmail(String email){
//    }
//    GETTER
}
