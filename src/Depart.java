import java.util.Objects;

public class Depart implements Comparable<Depart>{
    private int id ;
    private String nomDepart;
    private int NombreEmploye;

    public Depart() {}

    public Depart(int id, String nomDepart, int NombreEmploye) {
        this.id = id;
        this.nomDepart = nomDepart;
        this.NombreEmploye = NombreEmploye;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomDepart() {
        return nomDepart;
    }

    public void setNomDepart(String nomDepart) {
        this.nomDepart = nomDepart;
    }

    public int getNombreEmploye() {
        return NombreEmploye;
    }

    public void setNombreEmploye(int nombreEmploye) {
        NombreEmploye = nombreEmploye;
    }

    @Override
    public String toString() {
        return "Depart{" +
                "id=" + id +
                ", nomDepart='" + nomDepart + '\'' +
                ", NombreEmploye=" + NombreEmploye +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Depart depart = (Depart) o;
        return id == depart.id && Objects.equals(nomDepart, depart.nomDepart);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nomDepart);
    }

    @Override
    public int compareTo(Depart o) {
        return this.id-o.id;
    }

}
