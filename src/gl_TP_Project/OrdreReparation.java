package gl_TP_Project;

public class OrdreReparation {

	private String numero, demandeClient, motifAnnulation;
	private DateHeure dateOuverture;
	private Utilisateur ouvertPar;
	
	// etat here needs a recheck
	private EtatOR etat;
	//
	
	private boolean aucunePieceConfirmee = false;
	
	public OrdreReparation() {}
	
	public OrdreReparation(String num, String demande, Utilisateur auteur, DateHeure date) {
		this.numero = num;
		this.demandeClient = demande;
		this.ouvertPar = auteur;
		this.dateOuverture = date;
	}
	
	public FicheDiagnostic remplirDiagnostic(String etatVehicule, String rapport, DateHeure date, Utilisateur auteur) {
		FicheDiagnostic ficheDiag = new FicheDiagnostic(etatVehicule, rapport, date, auteur);
		return ficheDiag;
	}
	
}
