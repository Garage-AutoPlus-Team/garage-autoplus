package gl_TP_Project;

public class Main {

	public static void main(String[] args) {

		//  Utilisateurs
		Utilisateur recep = new Utilisateur("Karim", "U1", Role.RECEPTIONNAIRE);
		Utilisateur chef = new Utilisateur("Samir", "U2", Role.CHEF_ATELIER);

		//  Client + vehicule
		Client client = new Client("Ahmed", "Alger", "0555555555");
		Vehicule v = client.ajouterVehicule("12345-116-16", "Renault", "Clio");
		System.out.println("Client : " + client.getNom());
		System.out.println("Nombre de véhicules : " + client.getVehicules().size());

		//  Ouverture OR
		DateHeure d1 = new DateHeure(1, 12, 2026, 9, 0);
		OrdreReparation or = v.ouvrirOrdre("OR001", "Bruit au moteur", recep, d1);
		System.out.println("Etat de l'OR : " + or.getEtat());

		//  Diagnostic
		or.remplirDiagnostic("Courroie usée", "Changer la courroie", chef, d1);
		or.validerDiagnostic();
		System.out.println("Etat du diagnostic : " + or.getEtat());

		//  Emission Devis
		DateHeure d2 = new DateHeure(2, 12, 2026, 10, 30);
		or.emettre(d2);
		System.out.println("Etat du devis : " + or.getEtat());
		System.out.println("Statut devis : " + or.getDevis().getStatut());

		//  Accepter Devis
		or.accepter(new DateHeure(3, 12, 2026, 14, 0));
		System.out.println("Etat du devis : " + or.getEtat());
		System.out.println("Statut devis : " + or.getDevis().getStatut());

		//  Test expiration Devis (
		Devis devis2 = new Devis();
		devis2.emettre(d1); // émis le 01/12/2026, expire le 11/12/2026
		boolean expire = devis2.expirer(new DateHeure(20, 12, 2026, 9, 0));
		System.out.println("Devis expiré ? " + expire);
		System.out.println("Statut devis2 : " + devis2.getStatut());

		//  Test Annulation Ordre
		OrdreReparation or2 = v.ouvrirOrdre("OR002", "Freins", recep, d1);
		or2.annuler("Client absent");
		System.out.println("Etat OR002 : " + or2.getEtat());

		//   Affichage d'une date
		System.out.println("Date : " + d1.afficherDate());
	}
}