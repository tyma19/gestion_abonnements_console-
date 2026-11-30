package transport.service;

import transport.model.Abonnement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GestionAbonnements {

    // Clé = code de l'abonnement : empêche naturellement les doublons
    private final Map<String, Abonnement> abonnements = new LinkedHashMap<>();

    public void ajouterAbonnement(Abonnement ab) {
        if (ab == null) {
            throw new IllegalArgumentException("L'abonnement ne peut pas être null.");
        }
        if (abonnements.containsKey(ab.getCode())) {
            throw new IllegalArgumentException("Un abonnement avec le code " + ab.getCode() + " existe déjà.");
        }
        abonnements.put(ab.getCode(), ab);
    }

    public Abonnement rechercherParCode(String code) {
        return code == null ? null : abonnements.get(code.trim());
    }

    public List<Abonnement> rechercherParType(String type) {
        List<Abonnement> resultat = new ArrayList<>();
        for (Abonnement ab : abonnements.values()) {
            if (ab.getType().equalsIgnoreCase(type.trim())) {
                resultat.add(ab);
            }
        }
        return resultat;
    }

    public double calculerPrixMoyen() {
        if (abonnements.isEmpty()) {
            return 0;
        }
        double somme = 0;
        for (Abonnement ab : abonnements.values()) {
            somme += ab.getPrix();
        }
        return somme / abonnements.size();
    }

    public List<Abonnement> trierParPrixAsc() {
        List<Abonnement> liste = new ArrayList<>(abonnements.values());
        liste.sort(Comparator.comparingDouble(Abonnement::getPrix));
        return liste;
    }

    public List<Abonnement> getTous() {
        return Collections.unmodifiableList(new ArrayList<>(abonnements.values()));
    }
}
