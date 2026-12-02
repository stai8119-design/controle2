package ma.projet;

import entities.Vehicule;
import entities.Voiture;
import entities.Camion;
import entities.Moto;
public class Main {
	public static void main(String[] args) {
		 Vehicule[] vehicules = {
				 new Voiture(1,"AAAA","ZZZZZ",15.6, false, 0),
				 new Moto(2,"DDDD","WWWW",14.0,true, 0),
				 new Camion(3,"SSSS","TTTT",23.9,false, 0)
		 };
				
		for (Vehicule v : vehicules) {
			v.afficherDetails();
		}
	}

}
