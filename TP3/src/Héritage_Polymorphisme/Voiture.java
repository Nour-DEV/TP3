package Héritage_Polymorphisme;

public class Voiture extends Vehicule{
	private int nbPortes;
	
	public  Voiture (String matricule,String marque,int nbPortes) {
    	super(matricule,marque);
    	this.nbPortes=nbPortes;
    }
	 
	
	public void stationner() {
	    	System.out.print("La voiture se gare dans une place standard.");
	    }
	
	 public void afficher() {
		    super.afficher();
	    	System.out.print("nombre de portes: " + nbPortes);
	    }
	 
	 
    
}
