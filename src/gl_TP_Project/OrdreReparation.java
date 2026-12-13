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
	
	public FicheDiagnostic remplirDiagnostic(String etatVehicule, String rapport,Utilisateur auteur, DateHeure date) {
		ficheDiag = new FicheDiagnostic(etatVehicule, rapport, date, auteur);
		return ficheDiag;
	}
	
	public void validerDiagnostic() {
		if (ficheDiag != null && ficheDiag.estComplete()) {
			if (this.etat.equals(EtatOR.OUVERT)) {
				this.etat = EtatOR.DIAGNOSTIQUE;
			} 
			}
		}	
	
	public void accepter(DateHeure date) {
		if (this.devis.getStatut() == StatutDevis.EMIS) {
			this.devis.accepter(date);
			changerEtat(EtatOR.DEVIS_ACCEPTE);
		}
	}

	public void refuser() {
		if (this.devis.getStatut() == StatutDevis.EMIS) {
			this.devis.setStatut(StatutDevis.REFUSE);
			changerEtat(EtatOR.DIAGNOSTIQUE);
		}
	}
	
	public void annuler(String motif) {
		if (motif != null && !motif.isEmpty() && this.etat.permetAnnulation()) {
			this.motifAnnulation = motif;
			this.etat = EtatOR.ANNULE;
		}
	}
	
	public void changerEtat(EtatOR etat) {
		if (this.etat.peutPasserA(etat)) {
			this.etat = etat;
		}
	}
		
	public EtatOR getEtat() {
			return this.etat;
		}

	public Devis getDevis() {
			return this.devis;
		}	
	
	public void emettre(DateHeure date) {
		if (this.etat == EtatOR.DIAGNOSTIQUE && this.devis.getStatut() == StatutDevis.EN_PREPARATION) {
			this.devis.emettre(date);
			changerEtat(EtatOR.DEVIS_EMIS);
		}
	}
		
	}
	

	
