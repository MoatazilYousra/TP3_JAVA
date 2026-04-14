class Rectangle{
	double largeur;
	double hauteur;
	
	
	public Rectangle(double largeur, double hauteur) {
		this.largeur = largeur;
		this.hauteur = hauteur;
	}
	
	public void surface() {
		double surf = largeur*hauteur;
		System.out.println("La surface est: "+surf);
	}
	
	public void périmètre() {
		double perim = (largeur+hauteur)*2;
		System.out.println("Le périmètre est: "+perim);
	}
}
public class Ex2 {

	public static void main(String[] args) {
		Rectangle r = new Rectangle(10,12.5);
		r.surface();
		r.périmètre();
	}
}
