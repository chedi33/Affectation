import java.util.*;
import java.util.TreeMap;


public class AffectationHashMap {

    private HashMap<Employe, Departement> map = new HashMap<>();

    // 2. Ajouter une affectation
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (map.containsKey(e)) {
            System.out.println("⚠ L'employé " + e.getNom() + " est déjà affecté au département : "
                    + map.get(e).getNomDepartement());
        } else {
            map.put(e, d);
            System.out.println("✔ Affectation effectuée : " + e.getNom() + " → " + d.getNomDepartement());
        }
    }

    // 3.a Affichage des affectations
    public void afficherEmployesEtDepartements() {
        if (map.isEmpty()) {
            System.out.println("Aucune affectation trouvée.");
            return;
        }

        map.forEach((emp, dep) ->
                System.out.println(emp + " → " + dep)
        );
    }

    // 4. Supprimer un employé
    public void supprimerEmploye(Employe e) {
        if (map.remove(e) != null)
            System.out.println("✔ Employé supprimé : " + e.getNom());
        else
            System.out.println("⚠ Employé introuvable.");
    }

    // 5. Supprimer une affectation précise
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (map.containsKey(e) && map.get(e).equals(d)) {
            map.remove(e);
            System.out.println("✔ Affectation supprimée : " + e.getNom() + " → " + d.getNomDepartement());
        } else {
            System.out.println("⚠ Affectation non trouvée.");
        }
    }

    // 6. Afficher employés
    public void afficherEmployes() {
        map.keySet().forEach(System.out::println);
    }

    // 7. Afficher départements
    public void afficherDepartements() {
        map.values().stream().distinct().forEach(System.out::println);
    }

    // 8. Rechercher employé
    public boolean rechercherEmploye(Employe e) {
        return map.containsKey(e);
    }

    // 9. Rechercher département
    public boolean rechercherDepartement(Departement d) {
        return map.containsValue(d);
    }

    // 10. Tri des employés par ID
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(map);
    }
}
