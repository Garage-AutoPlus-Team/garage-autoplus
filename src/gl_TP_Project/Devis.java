package gl_TP_Project;

public class Devis {
	private StatutDevis statut = StatutDevis.EN_PREPARATION;
	private DateHeure dateEmission, dateLimiteValidite;
	
	
	public Devis() {};
	
	public Devis(StatutDevis statutDev, DateHeure dateEmission, DateHeure dateLimiteValidite) {
		this.dateEmission = dateEmission;
		this.dateLimiteValidite = dateLimiteValidite;
		this.statut = statutDev;
	}
	
	public void accepter(DateHeure date) {
		this.statut = StatutDevis.ACCEPTE;
	}
	
	public void refuser() {
		this.statut = StatutDevis.REFUSE;
	}
	
	public StatutDevis getStatut () {
		return this.statut;
	}
	
	public void setStatut(StatutDevis statut) {
		this.statut = statut;
	}
	
	public void emettre(DateHeure dateEmission) {
		this.dateEmission = dateEmission;
		this.dateLimiteValidite = dateEmission.calculerExpiration();
		this.statut = StatutDevis.EMIS;
	}
	
	public boolean expirer(DateHeure date) {
		if (this.statut == StatutDevis.EMIS && date.estApres(this.dateLimiteValidite)) {
			this.statut = StatutDevis.EXPIRE;
			return true;
		}
		return false;
	}
	
}
