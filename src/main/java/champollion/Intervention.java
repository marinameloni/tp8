package champollion;

import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;


public class Intervention {
    private final LocalDate debut;
    private final int heureDebut;
    private final int duree;
    private boolean annulee;
    private final UE ue;
    private final Salle salle;
    private final TypeIntervention type;

    public Intervention(UE ue, TypeIntervention type, int duree) {
        this((LocalDate) null, 0, duree, ue, null, type);
    }

    public Intervention(Date debut, int heureDebut, int duree, UE ue, Salle salle, TypeIntervention type) {
        this(debut == null ? null : debut.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate(),
                heureDebut, duree, ue, salle, type);
    }

    public Intervention(Date debut, int duree, boolean annulee, int heureDebut,
            UE ue, Salle salle, TypeIntervention type) {
        this(debut, heureDebut, duree, ue, salle, type);
        this.annulee = annulee;
    }

    public Intervention(LocalDate debut, int heureDebut, int duree, UE ue, Salle salle, TypeIntervention type) {
        if (heureDebut < 0 || heureDebut > 23) {
            throw new IllegalArgumentException("L'heure de début doit être comprise entre 0 et 23");
        }
        if (duree < 0) {
            throw new IllegalArgumentException("La durée doit être positive ou nulle");
        }
        this.debut = debut;
        this.heureDebut = heureDebut;
        this.duree = duree;
        this.ue = Objects.requireNonNull(ue, "L'UE est obligatoire");
        this.salle = salle;
        this.type = Objects.requireNonNull(type, "Le type d'intervention est obligatoire");
    }

    public LocalDate getDebut() {
        return debut;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public int getDuree() {
        return duree;
    }

    public boolean isAnnulee() {
        return annulee;
    }

    public boolean getAnnulee() {
        return annulee;
    }

    public void setAnnulee(boolean annulee) {
        this.annulee = annulee;
    }

    public UE getUe() {
        return ue;
    }

    public Salle getSalle() {
        return salle;
    }

    public TypeIntervention getType() {
        return type;
    }
}
