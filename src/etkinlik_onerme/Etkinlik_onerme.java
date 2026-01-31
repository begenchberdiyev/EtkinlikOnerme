
package etkinlik_onerme;

import com.sun.source.tree.BreakTree;
import java.util.Scanner;


public class Etkinlik_onerme {

   
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        
        System.out.print("Sicaklik degerini girin: ");
        double sicaklik_degeri= input.nextDouble();
        
        if(sicaklik_degeri < 5){
            System.out.println("Kayak yapmaya gidin..."); 
        }
        
        else if( sicaklik_degeri<15){
            System.out.println("Toyatro gidin...");
        }
        
        else if(sicaklik_degeri<25){
            System.out.println("Mangal yapin...");
        }
        
        else{
            System.out.println("Yuzmeye gidin....");
        }
    }
    
}
