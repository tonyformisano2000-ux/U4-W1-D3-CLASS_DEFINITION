package es2;

public class listaChiamate {
//    Attributi
    String numero;
    double durata;
//    Costruttore
    private listaChiamate(String number, double duration){
        numero=number;
        durata=duration;
    }
//    Metodi
// SETTER
    public void setNumero(String number){ //si usa void perché non deve restituire un valore ma solo effettuare un'azione
        numero=number;
    }
// GETTER
public String getNumero(){
        return numero;
}
public double getDurata(){
        return durata;
}
}
