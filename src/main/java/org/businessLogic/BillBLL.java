package org.businessLogic;

import org.dataAccess.BillDAO;
import org.model.Bill;

import java.util.List;

/**
 * Clasa de business logic pentru gestionarea facturilor.
 * Intermediază între interfața grafică și DAO-ul asociat.
 */
public class BillBLL {
    private final BillDAO billDAO = new BillDAO();

    /**
     * Salvează o factură în baza de date.
     *
     * @param bill obiectul de tip {@link Bill} ce urmează a fi salvat
     * @return ID-ul generat pentru factura salvată
     */
    public int saveBill(Bill bill) {
        return billDAO.insert(bill);
    }

    /**
     * Returnează lista tuturor facturilor din baza de date.
     *
     * @return listă de facturi
     */
    public List<Bill> findAll() {
        return billDAO.findAll();
    }
}
