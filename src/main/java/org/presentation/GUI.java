package org.presentation;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.util.List;

import org.businessLogic.*;
import org.connection.ConnectionFactory;
import org.model.*;

/**
 * Clasa principală care lansează interfața grafică a aplicației.
 * Reprezintă meniul principal și oferă acces la ferestrele de gestiune.
 */
public class GUI {
    public static void main(String[] args) {
        Connection connection = ConnectionFactory.getConnection();

        if (connection != null) {
            System.out.println("Conexiunea la baza de date a fost realizată cu succes!");
        } else {
            System.out.println("Conexiunea la baza de date a eșuat!");
        }
        ConnectionFactory.close(connection);
        SwingUtilities.invokeLater(GUI::createMainWindow);
    }

    /**
     * Creează fereastra principală cu butoane pentru fiecare modul: client, produs, comenzi, facturi.
     */
    private static void createMainWindow() {
        JFrame frame = new JFrame("Order Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));

        JButton clientButton = new JButton("Client Management");
        JButton productButton = new JButton("Product Management");
        JButton orderButton = new JButton("Order Management");
        JButton billButton = new JButton("View Bills");

        clientButton.addActionListener(e -> new ClientWindow());
        productButton.addActionListener(e -> new ProductWindow());
        orderButton.addActionListener(e -> new OrderWindow());
        billButton.addActionListener(e -> new BillWindow());

        panel.add(clientButton);
        panel.add(productButton);
        panel.add(orderButton);
        panel.add(billButton);

        frame.add(panel);
        frame.setVisible(true);
    }
}

/**
 * Fereastra de gestiune a clienților.
 * Permite adăugare, modificare, ștergere și listare clienți.
 */
class ClientWindow extends JFrame {
    private final ClientBLL clientBLL = new ClientBLL();

    public ClientWindow() {
        setTitle("Client Management");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel buttonsPanel = new JPanel();
        JButton insertBtn = new JButton("Insert");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton viewBtn = new JButton("Find All");

        buttonsPanel.add(insertBtn);
        buttonsPanel.add(updateBtn);
        buttonsPanel.add(deleteBtn);
        buttonsPanel.add(viewBtn);

        JScrollPane scrollPane = new JScrollPane();

        viewBtn.addActionListener(e -> {
            List<Client> clienti = clientBLL.findAll();
            JTable tabel = TableUtils.creeazaTabelDinLista(clienti);
            scrollPane.setViewportView(tabel);
        });

        insertBtn.addActionListener(e -> {
            try {
                String name = JOptionPane.showInputDialog("Nume:");
                String email = JOptionPane.showInputDialog("Email:");
                String address = JOptionPane.showInputDialog("Adresă:");
                int varsta = Integer.parseInt(JOptionPane.showInputDialog("Vârstă:"));

                clientBLL.insert(new Client(name, email, address, varsta));
                JOptionPane.showMessageDialog(null, "Client adăugat cu succes!");
            } catch (IllegalArgumentException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Eroare de validare", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Eroare neașteptată: " + ex.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        });

        deleteBtn.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID de șters:"));
            clientBLL.delete(id);
        });

        updateBtn.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID de modificat:"));
            String name = JOptionPane.showInputDialog("Nume nou:");
            String email = JOptionPane.showInputDialog("Email nou:");
            String address = JOptionPane.showInputDialog("Adresă nouă:");
            int age = Integer.parseInt(JOptionPane.showInputDialog("Vârstă nouă:"));
            clientBLL.update(new Client(id, name, email, address, age));
        });

        add(buttonsPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }
}

/**
 * Fereastra de gestiune a produselor.
 * Permite operații CRUD și afișarea produselor.
 */
class ProductWindow extends JFrame {
    private final ProductBLL productBLL = new ProductBLL();

    public ProductWindow() {
        setTitle("Product Management");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel buttonsPanel = new JPanel();
        JButton insertBtn = new JButton("Insert");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton viewBtn = new JButton("Find All");

        buttonsPanel.add(insertBtn);
        buttonsPanel.add(updateBtn);
        buttonsPanel.add(deleteBtn);
        buttonsPanel.add(viewBtn);

        JScrollPane scrollPane = new JScrollPane();

        viewBtn.addActionListener(e -> {
            List<Product> produse = productBLL.findAll();
            JTable tabel = TableUtils.creeazaTabelDinLista(produse);
            scrollPane.setViewportView(tabel);
        });

        insertBtn.addActionListener(e -> {
            try {
                String name = JOptionPane.showInputDialog("Nume produs:");
                if (name == null || name.trim().isEmpty()) {
                    throw new IllegalArgumentException("Numele produsului nu poate fi gol.");
                }

                String priceInput = JOptionPane.showInputDialog("Preț:");
                double price = Double.parseDouble(priceInput);

                String stockInput = JOptionPane.showInputDialog("Stoc:");
                int stock = Integer.parseInt(stockInput);

                productBLL.insert(new Product(name, price, stock));
                JOptionPane.showMessageDialog(null, "Produs adăugat cu succes!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Prețul și stocul trebuie să fie numere valide.", "Eroare", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Eroare de validare", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Eroare neașteptată: " + ex.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        });


        deleteBtn.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID de șters:"));
            productBLL.delete(id);
        });

        updateBtn.addActionListener(e -> {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID de modificat:"));
            String name = JOptionPane.showInputDialog("Nume nou:");
            double price = Double.parseDouble(JOptionPane.showInputDialog("Preț nou:"));
            int stock = Integer.parseInt(JOptionPane.showInputDialog("Stoc nou:"));
            productBLL.update(new Product(id, name, price, stock));
        });

        add(buttonsPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }
}

/**
 * Fereastra pentru plasarea și afișarea comenzilor.
 * La plasare, se generează automat și factura.
 */
class OrderWindow extends JFrame {
    private final OrderBLL orderBLL = new OrderBLL();
    private final ClientBLL clientBLL = new ClientBLL();
    private final ProductBLL productBLL = new ProductBLL();
    private final BillBLL billBLL = new BillBLL();

    public OrderWindow() {
        setTitle("Order Management");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        JButton placeOrderBtn = new JButton("Place Order");
        JButton viewOrdersBtn = new JButton("Find All Orders");
        panel.add(placeOrderBtn);
        panel.add(viewOrdersBtn);

        JScrollPane scrollPane = new JScrollPane();

        viewOrdersBtn.addActionListener(e -> {
            List<Orders> orders = orderBLL.findAll();
            JTable tabel = TableUtils.creeazaTabelDinLista(orders);
            scrollPane.setViewportView(tabel);
        });

        placeOrderBtn.addActionListener(e -> {
            try {
                int clientId = Integer.parseInt(JOptionPane.showInputDialog("ID client:"));
                int productId = Integer.parseInt(JOptionPane.showInputDialog("ID produs:"));
                int quantity = Integer.parseInt(JOptionPane.showInputDialog("Cantitate:"));

                int orderId = orderBLL.placeOrder(new Orders(clientId, productId, quantity));
                Product p = productBLL.findById(productId);
                Client c = clientBLL.findById(clientId);
                double total = quantity * p.getPrice();
                billBLL.saveBill(new Bill(0, orderId, c.getName(), p.getName(), quantity, total));
                JOptionPane.showMessageDialog(null, "Comandă plasată și factură generată!");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Eroare necunoscută: " + ex.getMessage(), "Eroare", JOptionPane.ERROR_MESSAGE);
            }
        });


        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }
}

/**
 * Fereastra pentru afișarea tuturor facturilor generate.
 */
class BillWindow extends JFrame {
    private final BillBLL billBLL = new BillBLL();

    public BillWindow() {
        setTitle("Bills");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        List<Bill> bills = billBLL.findAll();
        JTable tabel = TableUtils.creeazaTabelDinLista(bills);
        JScrollPane scrollPane = new JScrollPane(tabel);

        add(scrollPane, BorderLayout.CENTER);
        setVisible(true);
    }
}
