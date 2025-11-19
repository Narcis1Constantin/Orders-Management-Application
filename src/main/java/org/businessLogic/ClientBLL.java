package org.businessLogic;

import org.dataAccess.AbstractDAO;
import org.model.Client;

import java.util.List;

/**
 * Clasa de business logic pentru gestionarea clienților.
 * Oferă validări și interfață pentru operațiile CRUD.
 */
public class ClientBLL {
    private final AbstractDAO<Client> clnt = new AbstractDAO<>("client") {};

    /**
     * Caută un client după ID.
     *
     * @param id ID-ul clientului
     * @return clientul găsit sau {@code null} dacă nu există
     */
    public Client findById(int id) {
        return clnt.findById(id);
    }

    /**
     * Returnează lista tuturor clienților.
     *
     * @return listă de obiecte {@link Client}
     */
    public List<Client> findAll() {
        return clnt.findAll();
    }

    /**
     * Actualizează informațiile unui client.
     *
     * @param client obiectul client cu noile date
     */
    public void update(Client client) {
        clnt.update(client);
    }

    /**
     * Șterge un client după ID.
     *
     * @param id ID-ul clientului
     */
    public void delete(int id) {
        clnt.delete(id);
    }

    /**
     * Inserează un client nou în baza de date, cu validări.
     *
     * @param client obiectul client de inserat
     * @return ID-ul generat
     * @throws IllegalArgumentException dacă datele sunt invalide sau emailul există deja
     */
    public int insert(Client client) {
        if (client.getName() == null || client.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Numele clientului este obligatoriu.");
        }

        for (char c : client.getName().toCharArray()) {
            if (Character.isDigit(c)) {
                throw new IllegalArgumentException("Numele nu poate conține cifre.");
            }
        }

        if (client.getEmail() == null || client.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Emailul este obligatoriu.");
        }

        if (!client.getEmail().contains("@") || !client.getEmail().contains(".com")) {
            throw new IllegalArgumentException("Emailul nu este valid.");
        }

        if (client.getAddress() == null || client.getAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("Adresa este obligatorie.");
        }

        List<Client> clienti = clnt.findAll();
        boolean duplicat = clienti.stream()
                .anyMatch(c -> c.getEmail().equalsIgnoreCase(client.getEmail()));

        if (duplicat) {
            throw new IllegalArgumentException("Există deja un client cu acest email.");
        }

        return clnt.insert(client);
    }
}
