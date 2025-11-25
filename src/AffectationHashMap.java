import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map;

public class AffectationHashMap {

    private HashMap<Employe, Depart> affectations;

    public AffectationHashMap() {
        affectations = new HashMap<>();
    }
    public void ajouterEmployeDepartement(Employe e, Depart d) {
        affectations.put(e, d);
    }

    public void afficherEmployesEtDepartements() {
        System.out.println("Affectations Employés-Départements ");
        if (affectations.isEmpty()) {
            System.out.println("Aucune affectation.");
            return;
        }

        for (Map.Entry<Employe, Depart> entry : affectations.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public void supprimerEmploye(Employe e) {
        if (affectations.remove(e) != null) {
            System.out.println("Employé supprimé : " + e);
        } else {
            System.out.println("Employé non trouvé : " + e);
        }
    }
    public void supprimerEmployeEtDepartement(Employe e, Depart d) {
        Depart deptActuel = affectations.get(e);

        if (deptActuel != null && deptActuel.equals(d)) {
            affectations.remove(e);
            System.out.println("Affectation supprimée : " + e + " -> " + d);
        } else {
            System.out.println("Affectation non trouvée ");
        }

    }

    public void afficherEmployes() {

        if (affectations.isEmpty()) {
            System.out.println("Aucun employé.");
            return;
        }

        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
    }

    public void afficherDepartements() {
        if (affectations.isEmpty()) {
            System.out.println("Aucun département.");
            return;
        }

        Set<Depart> departements = new HashSet<>(affectations.values());
        for (Depart d : departements) {
            System.out.println(d);
        }
    }

    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }


    public boolean rechercherDepartement(Depart d) {
        return affectations.containsValue(d);
    }


    public TreeMap<Employe, Depart> trierMap() {
        return new TreeMap<>(affectations);
    }
}
