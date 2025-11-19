package org.businessLogic;

import org.dataAccess.AbstractDAO;
import org.model.Product;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Clasa de business logic pentru gestionarea produselor.
 * Intermediază operațiile dintre interfața grafică și nivelul de acces la date.
 */
public class ProductBLL {

    private final AbstractDAO<Product> prod = new AbstractDAO<Product>("product") {
    };

    /**
     * Caută un produs după ID.
     *
     * @param id ID-ul produsului
     * @return produsul găsit sau {@code null} dacă nu există
     */
    public Product findById(int id) {
        return prod.findById(id);
    }

    /**
     * Returnează lista tuturor produselor din baza de date.
     *
     * @return listă de produse
     */
    public List<Product> findAll() {
        return prod.findAll();
    }

    /**
     * Returnează lista de produse sortată descrescător după stoc.
     *
     * @return listă de produse sortate
     */
    public List<Product> findSortedByStock() {
        return prod.findAll().stream()
                .sorted((p1, p2) -> Integer.compare(p2.getStock(), p1.getStock()))
                .collect(Collectors.toList());
    }

    /**
     * Inserează un produs nou în baza de date, cu validare a câmpurilor.
     *
     * @param product produsul de inserat
     * @return ID-ul generat pentru produs
     * @throws IllegalArgumentException dacă datele sunt invalide
     */
    public int insert(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Numele produsului nu poate fi gol.");
        }

        if (product.getPrice() < 0.01) {
            throw new IllegalArgumentException("Prețul trebuie să fie mai mare decât 0.");
        }

        if (product.getStock() < 0) {
            throw new IllegalArgumentException("Stocul nu poate fi negativ.");
        }

        List<Product> produse = prod.findAll();
        boolean duplicat = produse.stream()
                .anyMatch(p -> p.getName().equalsIgnoreCase(product.getName()));

        if (duplicat) {
            throw new IllegalArgumentException("Produsul există deja.");
        }

        return prod.insert(product);
    }

    /**
     * Actualizează un produs existent.
     *
     * @param product produsul cu noile date
     */
    public void update(Product product) {
        prod.update(product);
    }

    /**
     * Șterge un produs după ID.
     *
     * @param id ID-ul produsului de șters
     */
    public void delete(int id) {
        prod.delete(id);
    }
}
