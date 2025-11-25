import java.util.Objects;

public class Employe implements Comparable<Employe> {
    private int id;
    private String nom;
    private String prenom;
    private String depart;
    private int grade; // int selon l'énoncé

    public Employe(){}

    public Employe(int id, String nom, String prenom, String depart, int grade) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.depart = depart;
        this.grade = grade;
    }

    // Getters / Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getDepart() { return depart; }
    public void setDepart(String depart) { this.depart = depart; }

    public int getGrade() { return grade; }
    public void setGrade(int grade) { this.grade = grade; }

    @Override
    public String toString() {
        return "Employe{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", depart='" + depart + '\'' +
                ", grade=" + grade +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employe employe = (Employe) o;
        return id == employe.id && Objects.equals(nom, employe.nom);
    }

    @Override
    public int compareTo(Employe o) {
        return this.id- o.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
