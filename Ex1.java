
class Point {
	 double x;
	 double y;
	
	public Point() {
		x = 0;
		y = 0;
    }
	public Point(double x, double y) {
		this.x = x;
		this.y = y;
	}
	public void afficher() {
		System.out.println("Point("+x+","+y+")");
	}
	public void déplacer(double dx, double dy) {
		x+= dx;
		y+=dy;
	}
	public void disOrigine() {
		double dis = (double)Math.sqrt(x*x + y*y);
		System.out.println("la distance a l'origine est: "+dis);
	}
	public void distance(double a, double b) {
		double dist = (double)Math.sqrt(Math.pow((x-a),2)+Math.pow((y-b),2));
		System.out.println("la distance entre les deux nombres est: "+dist);
	}
}
public class Ex1 {
	public static void main(String[] args) {
		Point P = new Point(4 , 8);
		P.afficher();
		P.déplacer(2, 3);
		P.afficher();
		P.disOrigine();
		P.distance(5, 1);	
}
}	


