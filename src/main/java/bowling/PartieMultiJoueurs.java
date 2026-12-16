package bowling;

import java.util.List;
import java.util.Objects;
import java.util.ArrayList;

public class PartieMultiJoueurs implements IPartieMultiJoueurs {
    private String[] nomsDesJoueurs;
    private List<PartieMonoJoueur> parties;
    private int indiceJoueurCourant;


    @Override
    public String demarreNouvellePartie(String[] nomsDesJoueurs) {

        if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
            throw new IllegalArgumentException("Aucun joueur");
        }

        this.nomsDesJoueurs = nomsDesJoueurs.clone();
        this.parties = new ArrayList<>();
        this.indiceJoueurCourant = 0;

        for (int i = 0; i < nomsDesJoueurs.length; i++) {
            parties.add(new PartieMonoJoueur());
        }

        return "Prochain tir : joueur " + nomsDesJoueurs[0]
                + ", tour n° 1, boule n° 1";
    }

    @Override
    public String enregistreLancer(int nombreDeQuillesAbattues) {

        if (parties == null) {
            throw new IllegalStateException("Partie non démarrée");
        }

        PartieMonoJoueur partie = parties.get(indiceJoueurCourant);

        boolean tourContinue = partie.enregistreLancer(nombreDeQuillesAbattues);

        if (!tourContinue) {
            indiceJoueurCourant++;

            if (indiceJoueurCourant == parties.size()) {
                indiceJoueurCourant = 0;
            }
        }

        if (parties.get(indiceJoueurCourant).estTerminee()) {
            return "Partie terminée";
        }

        return prochainTir();
    }

    @Override
    public int scorePour(String nomDuJoueur) {

        if (parties != null) {
            for (int i = 0; i < nomsDesJoueurs.length; i++) {

                if (Objects.equals(nomsDesJoueurs[i], nomDuJoueur)) {
                    return parties.get(i).score();
                }
            }
        }

        throw new IllegalArgumentException("Joueur inconnu");
    }

    private String prochainTir() {

    PartieMonoJoueur partie = parties.get(indiceJoueurCourant);

    return "Prochain tir : joueur " + nomsDesJoueurs[indiceJoueurCourant]
            + ", tour n° " + partie.numeroTourCourant()
            + ", boule n° " + partie.numeroProchainLancer();
    }
}