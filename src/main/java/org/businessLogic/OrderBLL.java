package org.businessLogic;

import org.dataAccess.AbstractDAO;
import org.model.Orders;
import org.model.Product;

import java.util.List;

/**
 * Clasa de business logic pentru gestionarea comenzilor.
 * Validează comenzile și actualizează automat stocul produselor.
 */
public class OrderBLL {
    private final AbstractDAO<Orders> orders = new AbstractDAO<>("orders") {};
    private final AbstractDAO<Product> products = new AbstractDAO<>("product") {};

    /**
     * Plasează o comandă și actualizează stocul produsului.
     *
     * @param order comanda de plasat
     * @return ID-ul comenzii salvate
     * @throws IllegalArgumentException dacă stocul este insuficient
     */
    public int placeOrder(Orders order) {
        Product produs = products.findById(order.getProduct_id());

        if (produs.getStock() < order.getQuantity()) {
            throw new IllegalArgumentException("Stoc insuficient.");
        }

        produs.setStock(produs.getStock() - order.getQuantity());
        products.update(produs);

        return orders.insert(order);
    }

    /**
     * Returnează lista tuturor comenzilor.
     *
     * @return listă de obiecte {@link Orders}
     */
    public List<Orders> findAll() {
        return orders.findAll();
    }
}
