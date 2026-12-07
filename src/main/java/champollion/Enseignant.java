package champollion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {
    private static final int SEUIL_SERVICE = 192;
    private final Map<UE, ServicePrevu> servicesPrevus = new HashMap<>();
    private final List<Intervention> interventions = new ArrayList<>();

    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD" Pour le calcul : 1 heure
     * de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure de TP vaut 0,75h
     * "équivalent TD"
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevues() {
        double total = 0;
        for (ServicePrevu service : servicesPrevus.values()) {
            total += heuresEquivalentes(service);
        }
        return (int) Math.round(total);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue) {
        if (ue == null) {
            throw new IllegalArgumentException("L'UE ne peut pas être null");
        }
        ServicePrevu service = servicesPrevus.get(ue);
        return service == null ? 0 : (int) Math.round(heuresEquivalentes(service));
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant
     *
     * @param ue l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        if (ue == null) {
            throw new IllegalArgumentException("L'UE ne peut pas être null");
        }
        ServicePrevu service = servicesPrevus.get(ue);
        if (service == null) {
            servicesPrevus.put(ue, new ServicePrevu(volumeCM, volumeTD, volumeTP));
        } else {
            service.ajouteVolumes(volumeCM, volumeTD, volumeTP);
        }
    }

    /**
     * Ajoute une intervention si le volume prévu pour son UE et son type n'est pas dépassé.
     *
     * @param intervention intervention planifiée
     * @throws IllegalArgumentException si le volume prévu serait dépassé
     */
    public void ajouteIntervention(Intervention intervention) {
        if (intervention == null) {
            throw new IllegalArgumentException("L'intervention ne peut pas être null");
        }
        if (intervention.isAnnulee()) {
            interventions.add(intervention);
            return;
        }
        int restant = resteAPlanifier(intervention.getUe(), intervention.getType());
        if (intervention.getDuree() > restant) {
            throw new IllegalArgumentException("Le service prévu pour cette UE et ce type serait dépassé");
        }
        interventions.add(intervention);
    }

    /**
     * Retourne le volume prévu en heures équivalent TD.
     */
    public boolean enSousService() {
        return heuresPrevues() < SEUIL_SERVICE;
    }

    /**
     * Retourne le volume horaire encore à planifier pour l'UE et le type indiqués.
     */
    public int resteAPlanifier(UE ue, TypeIntervention type) {
        if (ue == null || type == null) {
            throw new IllegalArgumentException("L'UE et le type d'intervention sont obligatoires");
        }
        ServicePrevu service = servicesPrevus.get(ue);
        int prevu = service == null ? 0 : service.getVolume(type);
        int planifie = 0;
        for (Intervention intervention : interventions) {
            if (!intervention.isAnnulee() && intervention.getUe() == ue && intervention.getType() == type) {
                planifie = Math.addExact(planifie, intervention.getDuree());
            }
        }
        return prevu - planifie;
    }

    private static double heuresEquivalentes(ServicePrevu service) {
        return 1.5 * service.getVolumeCM() + service.getVolumeTD() + 0.75 * service.getVolumeTP();
    }

}
