package entities;

public class Moto extends Vehicule{
	private int cylindre;
	

	public Moto(int id, String immatriculation, String marque, double tarifJournalier, boolean disponible,
			int cylindre) {
		super(id, immatriculation, marque, tarifJournalier, disponible);
		this.cylindre = cylindre;
	}

	public int getCylindre() {
		return cylindre;
	}

	@Override
	public double calculerCout(int nbJours) {
		if(cylindre>500) {
			return tarifJournalier*(nbJours+30);
		}else {
			return tarifJournalier*nbJours;
		}
		
	}

	@Override
	public String toString() {
		return "Moto [cylindre=" + cylindre + ", id=" + id + ", immatriculation=" + immatriculation + ", marque="
				+ marque + ", tarifJournalier=" + tarifJournalier + ", disponible=" + disponible + "]";
	}

	

}
