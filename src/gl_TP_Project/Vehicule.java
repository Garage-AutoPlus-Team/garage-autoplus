package gl_TP_Project;
import java.util.*;

public class Vehicule {
	
	private String immatriculation, marque, modele;
	private List<OrdreReparation> ordreReparations = new ArrayList<>();
	
	public Vehicule() {};
	
	public Vehicule(String immatric, String marque, String modele) {
		this.immatriculation = immatric;
		this.marque = marque;
		this.modele = modele;
	}
	
	public OrdreReparation ouvrirOrdre(String num, String demande, Utilisateur auteur, DateHeure date) {
		OrdreReparation or = new OrdreReparation(num, demande, auteur, date);
		ordreReparations.add(or);
		return or;
	}
	
	
}
