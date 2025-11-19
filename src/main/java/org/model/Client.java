package org.model;

/**
 * Reprezintă un client care poate plasa comenzi.
 * Conține informații precum nume, email, adresă și vârstă.
 */
public class Client {
    private int id;
    private String name;
    private String email;
    private String address;
    private int age;

    /**
     * Constructor fără parametri, necesar pentru instanțiere prin reflecție.
     */
    public Client() {
    }

    /**
     * Constructor complet, inclusiv cu ID (util la citirea din baza de date).
     *
     * @param id      ID-ul clientului
     * @param name    Numele clientului
     * @param address Adresa clientului
     * @param email   Emailul clientului
     * @param age     Vârsta clientului
     */
    public Client(int id, String name, String address, String email, int age) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.age = age;
    }

    /**
     * Constructor fără ID (util la inserarea unui client nou).
     *
     * @param name    Numele clientului
     * @param email   Emailul clientului
     * @param address Adresa clientului
     * @param age     Vârsta clientului
     */
    public Client(String name, String email, String address, int age) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.age = age;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
