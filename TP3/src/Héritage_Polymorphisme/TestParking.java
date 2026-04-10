package Héritage_Polymorphisme;

public class TestParking {

	public static void main(String[] args) {
		 Vehicule[] v = new Vehicule[4];
		
		 v[0] = new Voiture("A123", "Toyota", 4);
	     v[1] = new Voiture("B456", "Renault", 5);
	     v[2] = new Moto("C789", "Yamaha", true);
	     v[3] = new Camion("D000", "Volvo", 12000);
	     
	     for (int i=0;i<v.length;i++) {
	    	 v[i].stationner();
	    	 v[i].afficher();
	         System.out.println("-------------");
	     }
	     
	     System.out.println("=== Les voitures ===");
	     for (int i=0;i<v.length;i++) {
	    	  if (v[i] instanceof Voiture) {
	    		  v[i].afficher();
	                System.out.println("-------------");
	            }
	     }
	     

	        Vehicule x = new Moto("11C22", "Yamaha", true);
	        Voiture v1 = (Voiture) x;
	        System.out.println("Downcasting réussi !");
	     

	}

}
