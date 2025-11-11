import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe> {

    List<Employe> emp = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe employe) {
        emp.add(employe);
    }
   // recherche par nom
    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : emp) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }
    // recherche par employe
    @Override
    public boolean rechercherEmploye(Employe employe) {
        return emp.contains(employe);
    }

    @Override
    public void supprimerEmploye(Employe employe) {

        emp.remove(employe);
    }


    @Override
    public void displayEmploye() {
        Iterator<Employe> it = emp.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    // Tri par id
    @Override
    public void trierEmployeParId() {
        Collections.sort(emp);
    }

    // Tri par nom, departement puis grade
    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        Collections.sort(emp, new Comparator<Employe>() {
            @Override
            public int compare(Employe e1, Employe e2) {
                int cmp = e1.getNom().compareToIgnoreCase(e2.getNom());
                if (cmp != 0) return cmp;

                cmp = e1.getDepart().compareToIgnoreCase(e2.getDepart());
                if (cmp != 0) return cmp;

                return Integer.compare(e1.getGrade(), e2.getGrade());
            }
        });
    }
}
