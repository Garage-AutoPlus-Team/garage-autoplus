package gl_TP_Project;

public class OrdreReparation {

	private String numero, demandeClient, motifAnnulation;
	private DateHeure dateOuverture; 
	private Utilisateur ouvertPar;
	private EtatOR etat = EtatOR.OUVERT;
	private boolean aucunePieceConfirmee = false;
	private FicheDiagnostic ficheDiag;
	private Vehicule vehicule;
	private Devis devis = new Devis();
	
	
	public OrdreReparation() {}
	
	public OrdreReparation(String num, String demande, Utilisateur auteur, DateHeure date) {
		this.numero = num;
		this.demandeClient = demande;
		this.ouvertPar = auteur;
		this.dateOuverture = date;
	}
	
	public FicheDiagnostic remplirDiagnostic(String etatVehicule, String rapport, DateHeure date, Utilisateur auteur) {
		ficheDiag = new FicheDiagnostic(etatVehicule, rapport, date, auteur);
		return ficheDiag;
	}
	
	public void validerDiagnostic() {
		if (ficheDiag != null && ficheDiag.estComplete()) {
			if (this.etat.equals(EtatOR.OUVERT)) {
				this.etat = EtatOR.DIAGNOSTIQUE;
				this.devis.setStatut(StatutDevis.EMIS);
			} else {
				return;
			}
		}	
	}
	
	public void accepterDevis(DateHeure date) {
		this.devis.accepter(date);
	}
	
	public void refuserDevis() {
		if (this.etat == EtatOR.ANNULE) {
			this.devis.setStatut(StatutDevis.REFUSE);
		}
	}
	
	public void annuler(String motif) {
		this.motifAnnulation = motif;
		this.etat = EtatOR.ANNULE;
	}
	
	public void changerEtat(EtatOR etat) {
		this.etat = etat;
	}
}
