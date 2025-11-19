package org.model;

/**
 * Reprezintă o factură generată după plasarea unei comenzi.
 *
 * @param id           ID-ul facturii
 * @param order_id     ID-ul comenzii asociate
 * @param client_name  Numele clientului
 * @param product_name Numele produsului
 * @param quantity     Cantitatea comandată
 * @param total_price  Prețul total al comenzii
 */
public record Bill(int id, int order_id, String client_name, String product_name, int quantity, double total_price) {
}
