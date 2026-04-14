class NombreComplexe{
	double reel,img;
	NombreComplexe(double reel,double img){
		this.reel = reel;
		this.img = img;
	}
	NombreComplexe addition(NombreComplexe x) {
		return new NombreComplexe(reel + x.reel , img + x.img);
	}
	NombreComplexe multiplication(NombreComplexe x) {
		return new NombreComplexe(reel*x.reel - img*x.img , reel*x.img + x.reel*img);
	}
	 void afficher() {
	        System.out.println(reel + " + i" + img);
	 }
}
public class Ex4 {

	public static void main(String[] args) {
		NombreComplexe x = new NombreComplexe(2,5);
		NombreComplexe y = new NombreComplexe(3,1);
        x.addition(y).afficher();
        x.multiplication(y).afficher();
	}

}
