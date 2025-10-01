package carte;

public class JeuDeCartes {
	
	private Configuration[] typesDeCartes;
	
	public JeuDeCartes() {
		typesDeCartes = new Configuration [19]; //????
	}
	
	private static class Configuration{
		private int nbExemplaires;
		private Carte carte;
		
		private Configuration(Carte carte, int nbExemplaires) {
			this.carte = carte;
			this.nbExemplaires = nbExemplaires;
		}
		
		public int getNbExemplaires() {
			return nbExemplaires;
		}
		
		public Carte getCarte() {
			return carte;
		}
		
	}
	
	public String affichageJeuDeCartes() {
		return "String";
	}
	
}
