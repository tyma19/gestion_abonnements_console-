package transport.service;

import transport.exception.AbonnementDejaSouscritException;
import transport.exception.LimiteAbonnementException;
import transport.exception.UsagerInexistantException;
import transport.model.Abonnement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestionSouscriptions {

    public static final int MAX_ABONNEMENTS = 5;

    private final GestionUsagers gestionUsagers;
    private final Map<String, List<Abonnement>> souscriptions = new HashMap<>();

    public GestionSouscriptions(GestionUsagers gestionUsagers) {
        this.gestionUsagers = gestionUsagers;
    }

    public void souscrire(String idUsager, Abonnement ab)
            throws UsagerInexistantException, AbonnementDejaSouscritException, LimiteAbonnementException {

        if (ab == null) {
            throw new IllegalArgumentException("L'abonnement ne peut pas être null.");
        }
        if (gestionUsagers.rechercher(idUsager) == null) {
            throw new UsagerInexistantException(idUsager);
        }
        String id = idUsager.trim();
        List<Abonnement> liste = souscriptions.computeIfAbsent(id, k -> new ArrayList<>());

        if (liste.contains(ab)) { // equals() compare les codes
            throw new AbonnementDejaSouscritException(id, ab.getCode());
        }
        if (liste.size() >= MAX_ABONNEMENTS) {
            throw new LimiteAbonnementException(id, MAX_ABONNEMENTS);
        }
        liste.add(ab);
    }

    public List<Abonnement> abonnementsUsager(String idUsager) throws UsagerInexistantException {
        if (gestionUsagers.rechercher(idUsager) == null) {
            throw new UsagerInexistantException(idUsager);
        }
        List<Abonnement> liste = souscriptions.get(idUsager.trim());
        if (liste == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList<>(liste));
    }

    public int nombreTotalSouscriptions() {
        int total = 0;
        for (List<Abonnement> liste : souscriptions.values()) {
            total += liste.size();
        }
        return total;
    }

    public double totalRevenuActuel() {
        double total = 0;
        for (List<Abonnement> liste : souscriptions.values()) {
            for (Abonnement ab : liste) {
                total += ab.getPrixFinal();
            }
        }
        return total;
    }
}
