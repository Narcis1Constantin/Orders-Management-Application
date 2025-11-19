package org.model;

/**
 * Reprezintă o comandă efectuată de un client pentru un anumit produs.
 * Conține referințe către client, produs și cantitatea comandată.
 */
public class Orders {
    private int id;
    private int client_id;
    private int product_id;
    private int quantity;

    /**
     * Constructor fără parametri necesar pentru instanțiere prin reflecție.
     */
    public Orders() {
    }

    /**
     * Constructor complet, inclusiv cu ID-ul comenzii (util la citire din bază).
     *
     * @param id         ID-ul comenzii
     * @param client_id  ID-ul clientului care a plasat comanda
     * @param product_id ID-ul produsului comandat
     * @param quantity   Cantitatea comandată
     */
    public Orders(int id, int client_id, int product_id, int quantity) {
        this.id = id;
        this.client_id = client_id;
        this.product_id = product_id;
        this.quantity = quantity;
    }

    /**
     * Constructor fără ID (util la inserarea unei comenzi noi).
     *
     * @param client_id  ID-ul clientului
     * @param product_id ID-ul produsului
     * @param quantity   Cantitatea
     */
    public Orders(int client_id, int product_id, int quantity) {
        this.client_id = client_id;
        this.product_id = product_id;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClient_id() {
        return client_id;
    }

    public void setClient_id(int client_id) {
        this.client_id = client_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
