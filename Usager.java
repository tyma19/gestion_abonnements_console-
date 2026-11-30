package transport.model;

import java.util.Objects;

public class Usager {

    private final String numeroId;
    private String nom;
    private String email;
    private int age;

    public Usager(String numeroId, String nom, String email, int age) {
        if (numeroId == null || numeroId.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro d'identification ne peut pas être vide.");
        }
        this.numeroId = numeroId.trim();
        setNom(nom);
        setEmail(email);
        setAge(age);
    }

    public String getNumeroId() {
        return numeroId;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public void setNom(String nom) {
        if (nom == null || nom.trim().length() < 2) {
            throw new IllegalArgumentException("Le nom doit contenir au moins 2 caractères.");
        }
        this.nom = nom.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("L'email doit contenir le caractère '@'.");
        }
        this.email = email.trim();
    }

    public void setAge(int age) {
        if (age < 16) {
            throw new IllegalArgumentException("L'âge doit être supérieur ou égal à 16 ans.");
        }
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usager)) return false;
        return numeroId.equals(((Usager) o).numeroId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroId);
    }

    @Override
    public String toString() {
        return String.format("Usager [id=%s, nom=%s, email=%s, age=%d]", numeroId, nom, email, age);
    }
}
