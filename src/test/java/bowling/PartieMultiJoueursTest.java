package bowling;
    
    import static org.junit.jupiter.api.Assertions.*;
    import org.junit.jupiter.api.BeforeEach;
    import org.junit.jupiter.api.Test;
    
    class PartieMultiJoueursTest {
    
        private PartieMultiJoueurs partie;
    
        @BeforeEach
        void setUp() {
            partie = new PartieMultiJoueurs();
        }
    
        @Test
        void demarragePartie() {
            String[] joueurs = {"Pierre", "Paul"};
    
            assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 1",
                    partie.demarreNouvellePartie(joueurs));
    
            assertEquals(0, partie.scorePour("Pierre"));
            assertEquals(0, partie.scorePour("Paul"));
        }
    
        @Test
        void tableauVide() {
            assertThrows(IllegalArgumentException.class,
                    () -> partie.demarreNouvellePartie(new String[0]));
        }
    
        @Test
        void tableauNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> partie.demarreNouvellePartie(null));
        }
    
        @Test
        void lancerAvantDemarrage() {
            assertThrows(IllegalStateException.class,
                    () -> partie.enregistreLancer(5));
        }
    
        @Test
        void changementJoueur() {
            partie.demarreNouvellePartie(new String[]{"Pierre", "Paul"});
    
            assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 2",
                    partie.enregistreLancer(5));
    
            assertEquals("Prochain tir : joueur Paul, tour n° 1, boule n° 1",
                    partie.enregistreLancer(3));
        }
    
        @Test
        void changementJoueurApresStrike() {
            partie.demarreNouvellePartie(new String[]{"Pierre", "Paul"});
    
            assertEquals("Prochain tir : joueur Paul, tour n° 1, boule n° 1",
                    partie.enregistreLancer(10));
    
            assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 1",
                    partie.enregistreLancer(10));
        }
    
        @Test
        void scoresIndependants() {
            partie.demarreNouvellePartie(new String[]{"Pierre", "Paul"});
    
            partie.enregistreLancer(5);
            partie.enregistreLancer(3);
            partie.enregistreLancer(10);
            partie.enregistreLancer(7);
            partie.enregistreLancer(3);
    
            assertEquals(18, partie.scorePour("Pierre"));
            assertEquals(10, partie.scorePour("Paul"));
        }
    
        @Test
        void joueurInconnu() {
            assertThrows(IllegalArgumentException.class,
                    () -> partie.scorePour("Jacques"));
    
            partie.demarreNouvellePartie(new String[]{"Pierre", "Paul"});
    
            assertThrows(IllegalArgumentException.class,
                    () -> partie.scorePour("Jacques"));
        }
    
        @Test
        void finDePartie() {
            partie.demarreNouvellePartie(new String[]{"Pierre", "Paul"});
    
            for (int i = 0; i < 39; i++) {
                partie.enregistreLancer(1);
            }
    
            assertEquals("Partie terminée", partie.enregistreLancer(1));
    
            assertEquals(20, partie.scorePour("Pierre"));
            assertEquals(20, partie.scorePour("Paul"));
        }
    
        @Test
        void nouvellePartie() {
            partie.demarreNouvellePartie(new String[]{"Pierre"});
    
            partie.enregistreLancer(10);
    
            partie.demarreNouvellePartie(new String[]{"Paul"});
    
            assertEquals(0, partie.scorePour("Paul"));
            assertThrows(IllegalArgumentException.class,
                    () -> partie.scorePour("Pierre"));
        }
}
    
