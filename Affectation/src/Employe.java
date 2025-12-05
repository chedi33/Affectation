public class Employe implements Comparable<Employe> {
    private int id;
    private String nom;

    public Employe() {}

    public Employe(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }

    @Override
    public String toString() {
        return "Employe{" + "id=" + id + ", nom='" + nom + '\'' + '}';
    }

    @Override
    public int compareTo(Employe o) {
        return Integer.compare(this.id, o.id);
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Employe)) return false;
        Employe e = (Employe) obj;
        return this.id == e.id;
    }
}
