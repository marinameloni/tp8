package champollion;

/**
 * Volumes horaires prévus pour un enseignant dans une UE.
 */
public class ServicePrevu {
    private int volumeCM;
    private int volumeTD;
    private int volumeTP;

    public ServicePrevu() {
        this(0, 0, 0);
    }

    public ServicePrevu(int volumeCM, int volumeTD, int volumeTP) {
        verifierVolumes(volumeCM, volumeTD, volumeTP);
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }

    public void ajouteVolumes(int volumeCM, int volumeTD, int volumeTP) {
        verifierVolumes(volumeCM, volumeTD, volumeTP);
        int nouveauVolumeCM = Math.addExact(this.volumeCM, volumeCM);
        int nouveauVolumeTD = Math.addExact(this.volumeTD, volumeTD);
        int nouveauVolumeTP = Math.addExact(this.volumeTP, volumeTP);
        this.volumeCM = nouveauVolumeCM;
        this.volumeTD = nouveauVolumeTD;
        this.volumeTP = nouveauVolumeTP;
    }

    public int getVolume(TypeIntervention type) {
        if (type == null) {
            throw new IllegalArgumentException("Le type d'intervention ne peut pas être null");
        }
        switch (type) {
            case CM:
                return volumeCM;
            case TD:
                return volumeTD;
            case TP:
                return volumeTP;
            default:
                throw new IllegalArgumentException("Type d'intervention inconnu");
        }
    }

    public int getVolumeCM() {
        return volumeCM;
    }

    public int getVolumeTD() {
        return volumeTD;
    }

    public int getVolumeTP() {
        return volumeTP;
    }

    private static void verifierVolumes(int volumeCM, int volumeTD, int volumeTP) {
        if (volumeCM < 0 || volumeTD < 0 || volumeTP < 0) {
            throw new IllegalArgumentException("Les volumes horaires doivent être positifs ou nuls");
        }
    }
}
