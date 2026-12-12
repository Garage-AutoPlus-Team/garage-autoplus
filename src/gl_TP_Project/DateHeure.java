package gl_TP_Project;

public class DateHeure {
	private int jour;
    private int mois;
    private int annee;
    private int heure;
    private int minute;
    
    public DateHeure(int jour, int mois, int annee, int heure, int minute) {
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
        this.heure = heure;
        this.minute = minute;
    }
    
    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d %02d:%02d", jour, mois, annee, heure, minute);
    }
    
   
    public String afficherDate() {
    		return this.toString();
    	}
    
 // date d'expiration = cette date + 10 jours
    public DateHeure calculerExpiration() {
    	java.time.LocalDate d = java.time.LocalDate.of(annee, mois, jour).plusDays(10);
    	return new DateHeure(d.getDayOfMonth(), d.getMonthValue(), d.getYear(), heure, minute);
    }

    // vrai si cette date est après l'autre
    public boolean estApres(DateHeure autre) {
    	return (annee * 10000 + mois * 100 + jour) > (autre.annee * 10000 + autre.mois * 100 + autre.jour);
    }
    public void setDate(int jour, int mois, int annee) {
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
    }

    public void setTemps(int heure, int minute) {
        this.heure = heure;
        this.minute = minute;
    }

    public int getJour() { 
    		return jour; 
    	}
    public int getMois() { 
    		return mois; 
    	}
    public int getAnnee() { 
    		return annee; 
    	}
    public int getHeure() { 
    		return heure; 
    	}
    public int getMinute() { 
    		return minute; 
    	}

}
