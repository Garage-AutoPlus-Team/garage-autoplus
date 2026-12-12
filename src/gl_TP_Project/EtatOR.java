package gl_TP_Project;

public enum EtatOR {
	OUVERT, 
	DIAGNOSTIQUE, 
	DEVIS_EMIS, 
	DEVIS_ACCEPTE, 
	EN_ATTENTE_PIECES, 
	PIECES_RESERVEES,
	EN_COURS,
	ANNULE;
	
	public boolean estFinal() {
		return this == ANNULE;
	}

	public boolean permetAnnulation() {
		return this != ANNULE && this != EN_COURS;
	}

	public boolean permetChiffrage() {
		return this == OUVERT || this == DIAGNOSTIQUE;
	}

	public boolean peutPasserA(EtatOR cible) {
		if (this == ANNULE) {
			return false;
		}
		if (cible == ANNULE) {
			return permetAnnulation();
		}
		switch (this) {
			case OUVERT:
				return cible == DIAGNOSTIQUE;
			case DIAGNOSTIQUE:
				return cible == DEVIS_EMIS;
			case DEVIS_EMIS:
				return cible == DEVIS_ACCEPTE || cible == DIAGNOSTIQUE;
			case DEVIS_ACCEPTE:
				return cible == EN_ATTENTE_PIECES || cible == PIECES_RESERVEES;
			case EN_ATTENTE_PIECES:
				return cible == PIECES_RESERVEES;
			case PIECES_RESERVEES:
				return cible == EN_COURS;
			default:
				return false;
		}
	}
}
