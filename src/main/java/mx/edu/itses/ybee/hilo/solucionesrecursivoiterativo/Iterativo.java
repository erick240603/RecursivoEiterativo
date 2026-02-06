package mx.edu.itses.ybee.hilo.solucionesrecursivoiterativo;

public class Iterativo {
    public int contarIterativo(int n){
        n=Math.abs(n);
        if (n==0) return 1;
        
        int contador = 0;
        while(n>0){
            n = n/10;
            contador ++;
        }
        return contador;
    }
    
    public int sumarIterativo(int [] arreglo){
        int suma=0;
        for (int i = 0; i < arreglo.length; i++) {
            suma=suma+arreglo[i];
        }
        return suma;
    }
    
    public int multiplicarIterativo (int a, int b){
        int resultado=0;
        for (int i = 0; i < b; i++) {
            resultado=resultado+a;
        }
        return resultado;
    }
    
}
