package carte;

public enum Type {
	FEU("Feu rouge","Feu vert","Prioritaire"), 
	ESSENCE("Panne d'essence","Essence","Citerne d'essence"), 
	CREVAISON("Crevaison", "Roue de secour", "Increvable"), 
	ACCIDENT("Accident","Reparation","As du volant");
	
	private String nomAttaque;
	private String nomParade;
	private String nomBotte;

	
	private Type(String nomA, String nomP, String nomB) {
		this.nomAttaque = nomA;
		this.nomParade = nomP;
		this.nomBotte = nomB;

	}

	public String getNomAttaque() {
		return nomAttaque;
	}

	public String getNomParade() {
		return nomParade;
	}
	
	public String getNomBotte() {
		return nomBotte;
	}


}
