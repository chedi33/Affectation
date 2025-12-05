public class Departement {
    private int id;
    private String nomDepartement;
    private int nombreEmployes;

    public Departement() {}

    public Departement(int id, String nomDepartement, int nombreEmployes) {
        this.id = id;
        this.nomDepartement = nomDepartement;
        this.nombreEmployes = nombreEmployes;
    }

    public int getId() { return id; }
    public String getNomDepartement() { return nomDepartement; }

    @Override
    public String toString() {
        return "Departement{" + "id=" + id + ", nom='" + nomDepartement + '\'' + '}';
    }

    @Override
    public int hashCode() { return id; }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Departement)) return false;
        Departement d = (Departement) obj;
        return this.id == d.id;
    }
}
