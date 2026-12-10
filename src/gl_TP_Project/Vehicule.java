package gl_TP_Project;

public class Vehicule {
	
	private String immatriculation, marque, modele;

	
	public Vehicule() {}
	
	public Vehicule(String immatric, String marque, String modele) {
		this.immatriculation = immatric;
		this.marque = marque;
		this.modele = modele;
	}
	
	public OrdreReparation ouvrirOrdre(String num, String demande, Utilisateur auteur, DateHeure date) {
		OrdreReparation or = new OrdreReparation(num, demande, auteur, date);
		return or;
	}
	
	
}
