import java.util.TreeMap;

public class Main {


    public static void main(String[] args) {

        // Création employés
        Employe e1 = new Employe(1, "Ali");
        Employe e2 = new Employe(2, "Sarra");
        Employe e3 = new Employe(3, "Karim");

        // Création départements
        Departement d1 = new Departement(10, "Informatique", 20);
        Departement d2 = new Departement(20, "Finance", 15);
        Departement d3 = new Departement(30, "RH", 8);

        // Création structure HashMap
        AffectationHashMap affect = new AffectationHashMap();

        // Ajout des affectations
        affect.ajouterEmployeDepartement(e1, d1);
        affect.ajouterEmployeDepartement(e2, d2);
        affect.ajouterEmployeDepartement(e3, d3);

        System.out.println("\n--- Affichage des affectations ---");
        affect.afficherEmployesEtDepartements();

        // TEST : ajouter un employé dans deux départements
        System.out.println("\n--- Test ajout double d’un même employé ---");
        affect.ajouterEmployeDepartement(e1, d2);   // devrait refuser

        // Suppression simple
        System.out.println("\n--- Suppression Employe 2 ---");
        affect.supprimerEmploye(e2);

        System.out.println("\n--- Liste employés ---");
        affect.afficherEmployes();

        System.out.println("\n--- Liste départements ---");
        affect.afficherDepartements();

        System.out.println("\n--- Recherche Employe 3 ---");
        System.out.println(affect.rechercherEmploye(e3));

        System.out.println("\n--- Recherche Departement Finance ---");
        System.out.println(affect.rechercherDepartement(d2));

        System.out.println("\n--- Tri Employés ---");
        TreeMap<Employe, Departement> sorted = affect.trierMap();
        sorted.forEach((emp, dep) ->
                System.out.println(emp + " → " + dep)
        );
    }
}
