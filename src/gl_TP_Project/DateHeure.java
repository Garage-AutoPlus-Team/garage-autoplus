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
    
    public int calculerExpiration(DateHeure d1, DateHeure d2) {
		return d2.jour - d1.jour;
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
