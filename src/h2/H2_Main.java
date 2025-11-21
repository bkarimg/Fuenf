package h2;

public class H2_Main {
	public static void main(String[] args) {
		
		int n = 50021;
        int digits = 0; 
        int [] a = new int[9];
        int index = a.length - 1;
        
        
        if (n == 0) {
            digits = 1; 
            
        } else {
        	
            while (n > 0) {
                digits++;           
                
           
            
        

     while (n > 0 && index >= 0) {
            
            // 1. Letzte Ziffer holen (30 % 10 = 0)
            int ziffer = n % 10;
            
            // 2. Ins Array speichern
            a[index] = ziffer;
            
            // 3. Letzte Ziffer abschneiden (30 / 10 = 3)
            n = n / 10;
            
            // 4. Im Array eins nach links gehen
            index--;
        }

        
        for (int i : a) {
            System.out.print(i + " ");
        }
	}
}
	}
}
