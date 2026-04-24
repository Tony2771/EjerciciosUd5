package ejerciciosAceptaelreto;

import java.util.Arrays;
import java.util.Scanner;

public class P_464 {
    
    static class Ciclista implements Comparable<Ciclista>{
        int tiempo;
        int posicion;
        
        public Ciclista(String tiempo){
            int h,m,s;
            
            h = Integer.parseInt(tiempo.substring(0,2));
            m = Integer.parseInt(tiempo.substring(3,5));
            s = Integer.parseInt(tiempo.substring(6));
            this.tiempo = s + m * 60 + h * 3600;
        }
        
        @Override
        public int compareTo(Ciclista o) {
            return this.tiempo - o.tiempo;
        }
        
    }
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int numCorredores;
        Ciclista[] ciclistas;
        Ciclista[] output;
        String tiempo;
        int posicion;
        
        while(in.hasNext()){
            numCorredores = in.nextInt();
            ciclistas = new Ciclista [numCorredores];
            output = new Ciclista [numCorredores];
            
            for (int i = 0; i < numCorredores; i++){
                ciclistas[i] = new Ciclista(in.next());
                output[i] = ciclistas[i];
            }
            
            Arrays.sort(ciclistas);
            
            posicion=1;
            ciclistas[0].posicion = posicion;
            for (int i = 1; i < numCorredores; i++) {
                if(ciclistas[i].tiempo > ciclistas[i-1].tiempo + 1)
                    posicion = i + 1;
                ciclistas[i].posicion = posicion;
            }
            
            for (int i = 0; i < output.length; i++)
                System.out.println(output[i].posicion);
            System.out.println("---");
        }
    }
}