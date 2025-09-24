package carte;

public abstract class Probleme extends Carte {

	private Type type;

	public Type getType() {
		return type;
	}

	public Probleme(Type type) {
		super();
		this.type = type;
	}
	


}
