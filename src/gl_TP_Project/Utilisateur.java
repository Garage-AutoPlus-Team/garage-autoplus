package gl_TP_Project;

public class Utilisateur {
	private String nom, identifiant;
	private Role role;
	
	
	public Utilisateur() {};
	
	public Utilisateur(String nom, String id, Role role) {
		this.nom = nom;
		this.identifiant = id;
		this.role = role;
	}
	
	@Override
	public String toString() { 
		return "Nom: " + this.nom + "\n" + "Identifiant: " + this.identifiant + "\n" + "Role: " + this.role;
	}
	
	public String afficherUtilisateur() {
		return this.toString();
	}
}
