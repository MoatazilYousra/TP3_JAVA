class CompteBancaire{
	long numero;
	double solde;
	CompteBancaire(long numero , double solde){
		this.numero = numero;
		this.solde = solde;
	}
	void deposer(double x) {
		solde+= x;
	}
	void retirer(double y) {
		if(y>solde)
			System.out.println("votre solde est insuffisant");
		else
			solde-=y;
	}
	void transferer(CompteBancaire pers , double z) {
		retirer(z);
		pers.deposer(z);
	}
	void affichersolde() {
		System.out.println("votre compte: "+numero+" votre solde: "+solde);
	}
}
public class Ex5 {

	public static void main(String[] args) {
		CompteBancaire pers1 = new CompteBancaire(21432876 , 10000);
		CompteBancaire pers2 = new CompteBancaire(90768451 , 7845);
		pers1.affichersolde();
		pers1.deposer(5333);
		pers1.affichersolde();
		pers1.transferer(pers2, 1000);
		pers1.affichersolde();
		pers2.affichersolde();		
	}

}
