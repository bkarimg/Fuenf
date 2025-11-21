package h3;

public class H3_Main {

    public static void main(String[] args) {
        

        int[][] einheiten = new int[2][15];
        
     
        einheiten[0] = new int[] {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        
       
        int input = 6279; 
        
        
        for (int i = 0; i < 15; i++) {
            
            // Welcher Schein/Münze ist gerade dran? (Wert aus Zeile 0 holen)
            int scheinWert = einheiten[0][i];
            
            
            int anzahl = input / scheinWert;
            
         
            einheiten[1][i] = anzahl;
            
            // Restbetrag berechnen ("Modulo")
            // Beispiel: 6279 % 5000 = 1279 (das bleibt übrig für die kleineren Scheine)
            input = input % scheinWert;
        }
        
  
        System.out.println("Geldstück | Anzahl");
        System.out.println("------------------");
        for(int i=0; i<15; i++) {
            // Nur anzeigen, wenn wir auch Scheine davon brauchen
            if(einheiten[1][i] > 0) {
                System.out.println(einheiten[0][i] + " Cent  : " + einheiten[1][i] + " mal");
            }
        }
    }
}