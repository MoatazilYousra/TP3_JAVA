class Voiture{
	String marque;
	int vitesse;
	Voiture(String marque){
		this.marque = marque;
		this.vitesse = 0;
	}
	void accelerer(int v) {
		vitesse += v;
		if(vitesse > 240)
			vitesse = 240;
	}
	 void freiner(int v) {
	        vitesse -= v;
	        if (vitesse < 0)
	            vitesse = 0;
	    }
}
public class Ex6 {
	public static void main(String[] args) {
		Voiture v = new Voiture("BMW");
		v.accelerer(115);
		System.out.println("votre vitesse est: "+v.vitesse);
		v.accelerer(180);
		System.out.println("votre vitesse est: "+v.vitesse);
		v.freiner(75);
		System.out.println("votre vitesse est: "+v.vitesse);
	}
}
