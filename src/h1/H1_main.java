package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Zahl meineZahl = new Zahl();
        
       
        meineZahl.num = 7;
        
       
        meineZahl.setEven();
        meineZahl.setPositive();
        meineZahl.setSmall();
        
       
        System.out.println("Die Zahl ist: " + meineZahl.num);
        System.out.println("Ist sie gerade? " + meineZahl.even);   // Erwartet: false
        System.out.println("Ist sie positiv? " + meineZahl.positive); // Erwartet: true
        System.out.println("Ist sie klein? " + meineZahl.small);
	}
		

}
