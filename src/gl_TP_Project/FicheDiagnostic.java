package gl_TP_Project;

public class FicheDiagnostic {

	private String etatVehicule, rapportTravail;
	private DateHeure date;
	private Utilisateur auteur;
	
	public FicheDiagnostic() {}
	
	public FicheDiagnostic(String etatVeh, String rapportTravail, DateHeure date, Utilisateur auteur) {
		this.etatVehicule = etatVeh;
		this.rapportTravail = rapportTravail;
		this.date = date;
		this.auteur = auteur;
	}
	
	
	public String getEtatVehicule() {
		return this.etatVehicule;
	}
	
	public String getRapportTravail() {
		return this.rapportTravail;
	}
	
	public String getDateTime() {
		return (this.date != null) ? this.date.afficherDate() : "Date non définie";
	}
	
	
	public String getAuteurFiche() {
		return (this.auteur != null) ? this.auteur.afficherUtilisateur() : "Auteur Inconnu";
	}
	
	public void setDateTime(DateHeure d) {
		if (d != null) {
			this.date = new DateHeure(d.getJour(), d.getMois(), d.getAnnee(), d.getHeure(), d.getMinute());
		}
	}
	
}
