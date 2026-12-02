package entities;

public abstract class  Vehicule {
	protected int id;
	protected String immatriculation;
	protected String marque;
	protected double tarifJournalier;
	protected boolean disponible;
	
	public Vehicule(int id, String immatriculation, String marque, double tarifJournalier, boolean disponible) {
		this.id = id;
		this.immatriculation = immatriculation;
		this.marque = marque;
		this.tarifJournalier = tarifJournalier;
		this.disponible = disponible;
	}

	public int getId() {
		return id;
	}

	public String getImmatriculation() {
		return immatriculation;
	}

	public String getMarque() {
		return marque;
	}

	public double getTarifJournalier() {
		return tarifJournalier;
	}

	public boolean isDisponible() {
		return disponible;
	}
	
	public abstract double calculerCout(int nbJours);
	public void afficherDetails() {
	
	}
	
	
	
	
	
	

}
