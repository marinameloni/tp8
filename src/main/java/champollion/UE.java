package champollion;

public class UE {
    private final String myIntitule;
    private int heuresCM;
    private int heuresTD;
    private int heuresTP;

    public UE(String intitule) {
        myIntitule = intitule;
    }

    public UE(String intitule, int heuresCM, int heuresTD, int heuresTP) {
        this(intitule);
        definirVolumes(heuresCM, heuresTD, heuresTP);
    }

    public String getIntitule() {
        return myIntitule;
    }

    public int getHeuresCM() {
        return heuresCM;
    }

    public int getHeuresTD() {
        return heuresTD;
    }

    public int getHeuresTP() {
        return heuresTP;
    }

    public void definirVolumes(int heuresCM, int heuresTD, int heuresTP) {
        if (heuresCM < 0 || heuresTD < 0 || heuresTP < 0) {
            throw new IllegalArgumentException("Les volumes horaires doivent être positifs ou nuls");
        }
        this.heuresCM = heuresCM;
        this.heuresTD = heuresTD;
        this.heuresTP = heuresTP;
    }
}
