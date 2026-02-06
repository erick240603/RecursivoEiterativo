package mx.edu.itses.ybee.hilo.solucionesrecursivoiterativo;

public class Recursivo {
    public int contarRecursivo(int n){
        n=Math.abs(n);
        if (n<10) {
            return 1;    
        }
        return 1 + contarRecursivo(n/10);
    }
    
    public  int sumarRecursivo(int [] arreglo, int indice){
        if (indice==arreglo.length) {
            return 0;
        }
        return arreglo[indice]+sumarRecursivo(arreglo, indice+1);
    }
    
    public int multiplicarRecursivo (int a, int b){
        if (b==1) {
            return a;
        }
        return a +multiplicarRecursivo(a,b-1);
    }
    
}
