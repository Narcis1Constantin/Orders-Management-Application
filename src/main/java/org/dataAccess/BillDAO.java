package org.dataAccess;

import org.connection.ConnectionFactory;
import org.model.Bill;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clasa DAO pentru gestionarea operațiilor pe tabela {@code log},
 * care reprezintă facturile generate în urma comenzilor.
 */
public class BillDAO {
    private static final String TableName = "log";

    /**
     * Inserează o nouă factură în tabela log.
     *
     * @param bill factura de salvat
     * @return ID-ul generat automat pentru factura inserată, sau -1 dacă a eșuat
     */
    public int insert(Bill bill) {
        String query = "INSERT INTO " + TableName +
                " (order_id,client_name,product_name,quantity,total_price) VALUES (?,?,?,?,?)";

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, bill.order_id());
            statement.setString(2, bill.client_name());
            statement.setString(3, bill.product_name());
            statement.setInt(4, bill.quantity());
            statement.setDouble(5, bill.total_price());

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    /**
     * Găsește și returnează toate facturile din tabela log.
     *
     * @return listă de obiecte {@link Bill}
     */
    public List<Bill> findAll() {
        List<Bill> bills = new ArrayList<>();
        String query = "SELECT * FROM " + TableName;

        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Bill bill = new Bill(
                        resultSet.getInt("id"),
                        resultSet.getInt("order_id"),
                        resultSet.getString("client_name"),
                        resultSet.getString("product_name"),
                        resultSet.getInt("quantity"),
                        resultSet.getDouble("total_price")
                );
                bills.add(bill);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bills;
    }
}
