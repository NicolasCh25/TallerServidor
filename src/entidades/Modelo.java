package entidades;

public class Modelo {
    //Operaciones
    public double sumar(double n1, double n2){
        return n1+n2;
    }
    public double restar(double n1, double n2){
        return n1-n2;
    }
    public double multiplicar(double n1, double n2){
        return n1*n2;
    }
    public double dividir(double n1, double n2){
        String error="";
        if(n2==0){
            System.out.println(error);
        }
        return n1/n2;
    }
}
