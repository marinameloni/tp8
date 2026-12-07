package champollion;

public class Salle {
    private final String intitule;
    private final int capacite;

    public Salle(String intitule, int capacite) {
        if (capacite < 0) {
            throw new IllegalArgumentException("La capacité doit être positive ou nulle");
        }
        this.intitule = intitule;
        this.capacite = capacite;
    }

    public String getIntitule() {
        return intitule;
    }

    public int getCapacite() {
        return capacite;
    }
}
