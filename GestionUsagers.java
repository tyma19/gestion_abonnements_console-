package transport.service;

import transport.model.Usager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GestionUsagers {


    private final Map<String, Usager> usagers = new LinkedHashMap<>();

    public void ajouterUsager(Usager u) {
        if (u == null) {
            throw new IllegalArgumentException("L'usager ne peut pas être null.");
        }
        if (usagers.containsKey(u.getNumeroId())) {
            throw new IllegalArgumentException("Un usager avec l'identifiant " + u.getNumeroId() + " existe déjà.");
        }
        usagers.put(u.getNumeroId(), u);
    }

    public Usager rechercher(String id) {
        return id == null ? null : usagers.get(id.trim());
    }

    public List<Usager> rechercherParNom(String mot) {
        List<Usager> resultat = new ArrayList<>();
        String motCle = mot.trim().toLowerCase();
        for (Usager u : usagers.values()) {
            if (u.getNom().toLowerCase().contains(motCle)) {
                resultat.add(u);
            }
        }
        return resultat;
    }

    public Set<String> listerEmails() {
        Set<String> emails = new HashSet<>();
        for (Usager u : usagers.values()) {
            emails.add(u.getEmail());
        }
        return emails;
    }

    public List<Usager> getTous() {
        return Collections.unmodifiableList(new ArrayList<>(usagers.values()));
    }
}
