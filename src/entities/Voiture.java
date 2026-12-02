package entities;

public class Voiture extends Vehicule{
	
	private int nbPlaces;
	
	public Voiture(int id, String immatriculation, String marque, double tarifJournalier, boolean disponible,
			int nbPlaces) {
		super(id, immatriculation, marque, tarifJournalier, disponible);
		this.nbPlaces = nbPlaces;
	}

	public int getNbPlaces() {
		return nbPlaces;
	}



	@Override
	public double calculerCout(int nbJours) {
		if(nbPlaces>5) {
			return tarifJournalier*(nbJours+50);
		}else
		return tarifJournalier*nbJours;
	}

	@Override
	public String toString() {
		return "Voiture [nbPlaces=" + nbPlaces + ", id=" + id + ", immatriculation=" + immatriculation + ", marque="
				+ marque + ", tarifJournalier=" + tarifJournalier + ", disponible=" + disponible + "]";
	}

	
	
	

}
