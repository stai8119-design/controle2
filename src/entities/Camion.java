package entities;

public class Camion extends Vehicule{
	private double charge;

	public Camion(int id, String immatriculation, String marque, double tarifJournalier, boolean disponible,
			double charge) {
		super(id, immatriculation, marque, tarifJournalier, disponible);
		this.charge = charge;
	}

	public double getCharge() {
		return charge;
	}


	@Override
	public double calculerCout(int nbJours) {
		if(charge>5) {
			return tarifJournalier*(nbJours+100);
		}else {
			return tarifJournalier*nbJours;
		}
		
		
	}

	@Override
	public String toString() {
		return "Camion [charge=" + charge + "]";
	}

	
}
