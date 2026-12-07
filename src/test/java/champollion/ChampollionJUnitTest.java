package champollion;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
    private Enseignant enseignant;
    private UE uml;
    private UE java;

    @BeforeEach
    public void setUp() {
        enseignant = new Enseignant("untel", "untel@gmail.com");
        uml = new UE("UML");
        java = new UE("Programmation en java");
    }

    @Test
    public void testNouvelEnseignantSansService() {
        assertEquals(0, enseignant.heuresPrevues());
        assertTrue(enseignant.enSousService());
        assertEquals(0, enseignant.heuresPrevuesPourUE(uml));
        assertEquals(0, enseignant.resteAPlanifier(uml, TypeIntervention.TD));
    }

    @Test
    public void testAjouteEnseignementCumuleLesVolumesEtCalculeLesEquivalences() {
        enseignant.ajouteEnseignement(uml, 1, 2, 1);
        enseignant.ajouteEnseignement(uml, 1, 3, 1);

        assertEquals(10, enseignant.heuresPrevuesPourUE(uml));
        assertEquals(10, enseignant.heuresPrevues());
        assertEquals(2, enseignant.resteAPlanifier(uml, TypeIntervention.CM));
        assertEquals(5, enseignant.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(2, enseignant.resteAPlanifier(uml, TypeIntervention.TP));
    }

    @Test
    public void testArronditLesHeuresEquivalentesAuPlusProche() {
        enseignant.ajouteEnseignement(uml, 1, 0, 0);
        assertEquals(2, enseignant.heuresPrevuesPourUE(uml));

        enseignant.ajouteEnseignement(java, 0, 0, 1);
        assertEquals(2, enseignant.heuresPrevues());
    }

    @Test
    public void testServicePrevuSousEtAuDessusDuSeuil() {
        enseignant.ajouteEnseignement(uml, 0, 191, 0);
        assertTrue(enseignant.enSousService());

        enseignant.ajouteEnseignement(uml, 0, 1, 0);
        assertFalse(enseignant.enSousService());
    }

    @Test
    public void testResteAPlanifierTientCompteDesInterventionsParUeEtParType() {
        enseignant.ajouteEnseignement(uml, 0, 5, 2);
        enseignant.ajouteEnseignement(java, 0, 7, 0);
        enseignant.ajouteIntervention(new Intervention(uml, TypeIntervention.TD, 3));
        enseignant.ajouteIntervention(new Intervention(uml, TypeIntervention.TP, 1));
        enseignant.ajouteIntervention(new Intervention(java, TypeIntervention.TD, 2));

        assertEquals(2, enseignant.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(1, enseignant.resteAPlanifier(uml, TypeIntervention.TP));
        assertEquals(5, enseignant.resteAPlanifier(java, TypeIntervention.TD));
        assertEquals(0, enseignant.resteAPlanifier(uml, TypeIntervention.CM));
    }

    @Test
    public void testInterventionAnnuleeNeConsommePasLeServicePrevu() {
        enseignant.ajouteEnseignement(uml, 0, 2, 0);
        Intervention intervention = new Intervention(uml, TypeIntervention.TD, 2);
        intervention.setAnnulee(true);

        enseignant.ajouteIntervention(intervention);

        assertEquals(2, enseignant.resteAPlanifier(uml, TypeIntervention.TD));
    }

    @Test
    public void testRefuseDeDepasserLeServicePrevu() {
        enseignant.ajouteEnseignement(uml, 0, 2, 0);
        enseignant.ajouteIntervention(new Intervention(uml, TypeIntervention.TD, 2));

        assertThrows(IllegalArgumentException.class,
                () -> enseignant.ajouteIntervention(new Intervention(uml, TypeIntervention.TD, 1)));
        assertEquals(0, enseignant.resteAPlanifier(uml, TypeIntervention.TD));
    }

    @Test
    public void testRefuseLesArgumentsInvalides() {
        assertThrows(IllegalArgumentException.class, () -> enseignant.ajouteEnseignement(null, 1, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> enseignant.ajouteEnseignement(uml, -1, 0, 0));
        enseignant.ajouteEnseignement(uml, 0, 1, 0);
        assertThrows(IllegalArgumentException.class, () -> enseignant.ajouteEnseignement(uml, 0, -1, 0));

        assertThrows(IllegalArgumentException.class, () -> enseignant.heuresPrevuesPourUE(null));
        assertThrows(IllegalArgumentException.class, () -> enseignant.ajouteIntervention(null));
        assertThrows(IllegalArgumentException.class, () -> enseignant.resteAPlanifier(null, TypeIntervention.TD));
        assertThrows(IllegalArgumentException.class, () -> enseignant.resteAPlanifier(uml, null));
    }
}
