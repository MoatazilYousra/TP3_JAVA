class Etudiant{
	String cne;
	double note;
	Etudiant(String cne ,double note){
		this.cne = cne;
		this.note = note;
	}
	 public String toString(){
		return "cne: "+cne+" ,note: "+note;
	 }
	 void estAdmis() {
		 if(note>=10)
			 System.out.println("vous etes admis");
		 else
			 System.out.println("vous etes refusé");
	 }
}
public class Ex3 {
	public static void main(String[] args) {
		Etudiant e = new Etudiant("Y397461225" , 16.5);
		System.out.println(e);
		e.estAdmis();
		
	}
}
