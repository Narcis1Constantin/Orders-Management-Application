package org.model;

/**
 * Reprezintă un produs disponibil pentru comandă.
 * Conține informații precum nume, preț și stoc.
 */
public class Product {
    private int id;
    private String name;
    private double price;
    private int stock;

    /**
     * Constructor gol necesar pentru reflecție și instanțiere generică.
     */
    public Product() {
    }

    /**
     * Constructor complet pentru inițializarea tuturor câmpurilor.
     *
     * @param id    ID-ul produsului
     * @param name  Numele produsului
     * @param price Prețul produsului
     * @param stock Stocul disponibil
     */
    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    /**
     * Constructor fără ID (util pentru inserări unde ID-ul este auto-generat).
     *
     * @param name  Numele produsului
     * @param price Prețul produsului
     * @param stock Stocul disponibil
     */
    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
