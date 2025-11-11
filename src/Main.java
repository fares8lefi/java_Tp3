//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employe e1 = new Employe(1,"fares","lefi","info",1);
        Employe e5 = new Employe(2,"fares","lefi","info",2);
        Employe e2 = new Employe(4,"fares","lefi","info",3);
        Employe e4 = new Employe(6,"fares","lefi","info",4);

        SocieteArrayList societe = new SocieteArrayList();
        // test d'ajout
        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e5);
        societe.ajouterEmploye(e4);
        societe.ajouterEmploye(e2);

        // affichage
        societe.displayEmploye();
        // remove
        System.out.println("remove test");
        societe.supprimerEmploye(e5);
        societe.displayEmploye();

        // recheche
        System.out.println(societe.rechercherEmploye(e5));
        System.out.println("recherche par nom "+societe.rechercherEmploye("fares"));
        // tri par id
        System.out.println("-------------tri par id -----------------");
        societe.trierEmployeParId();
        societe.displayEmploye();
        // tri par id et nom
        System.out.println("-------------tri par id et grafe-----------------");
        societe.trierEmployeParNomDepartementEtGrade();
        societe.displayEmploye();
    }
}