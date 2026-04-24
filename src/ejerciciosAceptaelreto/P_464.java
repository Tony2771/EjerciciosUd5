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
        String tiempo;
        
        while(in.hasNext()){
            numCorredores = in.nextInt();
            ciclistas = new Ciclista [numCorredores];
            
            for (int i = 0; i < numCorredores; i++)
                ciclistas[i] = new Ciclista(in.next());
            
            Arrays.sort(ciclistas);
            
            for (int i = 0; i < numCorredores; i++) {
                ciclistas[i].posicion = i + 1;
            }
            
        }
    }
}