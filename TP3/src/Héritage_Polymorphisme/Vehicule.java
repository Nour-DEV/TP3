package Héritage_Polymorphisme;

public class Vehicule {
    protected String matricule;
    protected String marque;
    
    public Vehicule (String matricule,String marque) {
    	this.matricule=matricule;
    	this.marque=marque;
    }
    
    public void stationner() {
    	System.out.print("Le véhicule se gare dans le parking.");
    }
    
    public void afficher() {
    	System.out.print("Matricule : " + matricule + ", Marque : " + marque);
    }
    
    
}
