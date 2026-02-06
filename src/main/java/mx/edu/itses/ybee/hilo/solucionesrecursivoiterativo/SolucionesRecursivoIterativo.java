package mx.edu.itses.ybee.hilo.solucionesrecursivoiterativo;

public class SolucionesRecursivoIterativo {

    public static void main(String[] args) {
        //ejercicio1
        int numero = 1;
        
        Recursivo resp1Rec = new Recursivo();
        Iterativo resp1Iter = new Iterativo ();
        
        int resRec1= resp1Rec.contarRecursivo(numero);
        int resIter1=resp1Iter.contarIterativo(numero);
        System.out.println("Ejercicio 1:\n");
        System.out.println("Respuesta Recursivo 1: " + resRec1);
        System.out.println("Respuesta Iterativo 1: " + resIter1);
        
        //ejercicio 2
        int[] miArreglo={1,2,3,4};
        
        Recursivo resp2Rec = new Recursivo();
        Iterativo resp2Iter = new Iterativo ();
        
        int resRec2=resp2Rec.sumarRecursivo(miArreglo,0);
        int resIter2=resp2Iter.sumarIterativo(miArreglo);
        System.out.println("\n\nEjercicio 2:\n");
        System.out.println("Respuesta Iterativo 2: "+resIter2);
        System.out.println("Respuesta Recursivo 2: "+resRec2);
        
        //ejercicio3
        int numA = 3;
        int numB = 4;
        
        int resRec3= resp1Rec.multiplicarRecursivo(numA, numB);
        int resIter3= resp1Iter.multiplicarIterativo(numA, numB);
        System.out.println("\nEjercicio 3;");
        System.out.println("Respuesta recursiva 3: "+resRec3);
        System.out.println("Respuesta iterativa 3: "+resIter3);
    }
}
