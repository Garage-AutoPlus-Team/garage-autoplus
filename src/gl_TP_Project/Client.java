package gl_TP_Project;
import java.util.List;
import java.util.ArrayList;

public class Client {

	private String nom, adresse, telephone;
	private List<Vehicule> vehicules = new ArrayList<>();
	
	public Client() {};
	
	public Client(String nom, String adr, String telephone) {
		this.nom = nom;
		this.adresse = adr;
		this.telephone = telephone;
	}
	
	
	public void modifierCoordonnées (String tel, String adr) {
		this.telephone = tel;
		this.adresse = adr;
	}
	
	public Vehicule ajouterVehicule (String immatriculation, String marque, String modele) {
		Vehicule v = new Vehicule(immatriculation, marque, modele);
		vehicules.add(v);
		return v;
	}
	
	public List<Vehicule> getVehicules() {
		return vehicules;
	}
	
	public String getNom() {
		return this.nom;
	}
	
	public void setNom(String newNom) {
		this.nom = newNom;
	}
	
	public String getAddress() {
		return this.adresse;
	}
	
	public void setAddress(String newAdd) {
		this.adresse = newAdd;
	}
	
	public String getTelephone() {
		return this.telephone;
	}
	
	public void setTelephone(String newTele) {
		this.telephone = newTele;
	}
}
