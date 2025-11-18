import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartement<Depart> {
    private HashSet<Depart> departements;
    @Override
    public void ajouterDepartement(Depart depart) {
        departements.add(depart);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        Iterator<Depart> it = departements.iterator();
        while (it.hasNext()) {
            Depart d = it.next();
            if (d.getNomDepart().equals(nomDepartement)) {
                System.out.println(" Département trouvé : " + d);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean rechercherDepartement(Depart depart) {
        if (departements.contains(depart)){
            return true ;
        }
        return false;
    }

    @Override
    public void supprimerDepartement(Depart depart) {
        departements.remove(depart);
    }

    @Override
    public void afficherDepartements() {
        Iterator<Depart> it = departements.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    @Override
    public void trierDepartementsParId() {

        TreeSet<Depart> tree = new TreeSet<>(
                new Comparator<Depart>() {
                    @Override
                    public int compare(Depart d1, Depart d2) {
                        return Integer.compare(d1.getId(), d2.getId());
                    }
                }
        );

        tree.addAll(departements);

        System.out.println(" Départements triés par ID ");
        for (Depart d : tree) {
            System.out.println(d);
        }
    }



    @Override
    public void trierDepartementsParNomEtNombreEmployes() {

    }

}
