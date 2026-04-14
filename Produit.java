import java.util.ArrayList;
class Produit{
	int id;
	String nom , description;
	float prix , quantite;
	Produit(int id, String nom, String description, float prix, float quantite){
		this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.quantite = quantite;
	}
	static ArrayList<Produit> liste = new ArrayList<>();
	static void ajouterProd(Produit p) {
        liste.add(p);
        System.out.println("Produit ajouté : " + p.nom);
    }
	 static void modifierProd(int id, String nouveauNom, float nouveauPrix, float nouvelleQte) {
	        for (Produit p : liste) {
	            if (p.id == id) {
	                p.nom      = nouveauNom;
	                p.prix     = nouveauPrix;
	                p.quantite = nouvelleQte;
	                System.out.println("Produit " + id + " modifié.");
	                return;
	            }
	        }
	        System.out.println("Produit introuvable !");
	    }
	 static void supprimerProd(int id) {
	        liste.removeIf(p -> p.id == id);
	        System.out.println("Produit " + id + " supprimé.");
	 }
	  static Produit getProduitByID(int id) {
	        for (Produit p : liste) {
	            if (p.id == id) return p;
	        }
	        return null;
	  }
	  static void getAllProduit() {
	        System.out.println("\n Liste des produits");
	        for (Produit p : liste) {
	            System.out.println("ID: "+p.id+", Nom: "+ p.nom+", Prix: "+ p.prix+"DH "+", Quantité: "+ p.quantite+", Description: "+p.description);
	        }}
	        
	  public static void main(String[] args) {
	        ajouterProd(new Produit(1, "Stylo",  "Stylo bleu",   5, 100));
	        ajouterProd(new Produit(2, "Cahier", "100 pages",   15,  50));
	        ajouterProd(new Produit(3, "lait",    "lait",   10,  20));
	        getAllProduit();
	        modifierProd(2, "120 pages", 18, 45);
	        supprimerProd(3);
	        Produit p = getProduitByID(1);
	        if (p != null)
	            System.out.println("Trouvé : " + p.nom + " à " + p.prix + " DH");
	        getAllProduit();
	   }
 }
	

