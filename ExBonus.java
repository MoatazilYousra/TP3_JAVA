import java.util.Scanner;
public class ExBonus {
	public static void main(String[] args) {
		 int n = (int)(Math.random() * 10) + 1;
		 Scanner sc = new Scanner(System.in);
	     int essai, tentatives = 0;
	     do {
	    	 System.out.print("Deviner le nombre: ");
	         essai = sc.nextInt();
	         tentatives++;

	          if (essai < n)
	        	  System.out.println("Plus grand!");
	          else if (essai > n)
	        	  System.out.println("Plus petit!");
	          } while (essai != n);
	     System.out.println("Bravo !");
	     System.out.println("Tentatives: " + tentatives);
	}
}

