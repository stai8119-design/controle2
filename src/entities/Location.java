package entities;

public class Location {
	private int id;
	private int nbJours;
	private Client client;
	private Vehicule vehicule;
	
	public Location(int id, int nbJours, Client client, Vehicule vehicule) {
		this.id = id;
		this.nbJours = nbJours;
		this.client = client;
		this.vehicule = vehicule;
	}

	public int getId() {
		return id;
	}

	public int getNbJours() {
		return nbJours;
	}

	public Client getClient() {
		return client;
	}

	public Vehicule getVehicule() {
		return vehicule;
	}

	@Override
	public String toString() {
		return "Location [id=" + id + ", nbJours=" + nbJours + ", client=" + client + ", vehicule=" + vehicule + "]";
	}
	
	
	

}
