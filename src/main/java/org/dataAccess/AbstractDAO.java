package org.dataAccess;

import org.connection.ConnectionFactory;

import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Clasă generică abstractă care oferă operații de bază CRUD
 * (Create, Read, Update, Delete) asupra unei tabele din baza de date.
 */
public abstract class AbstractDAO<T> {

    protected final Class<T> type;
    protected final String tableName;

    public AbstractDAO(String tableName) {
        this.type = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
        this.tableName = tableName;
    }

    public List<T> findAll() {
        String query = "SELECT * FROM " + tableName;
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            return createObjects(rs);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public T findById(int id) {
        String query = "SELECT * FROM " + tableName + " WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                List<T> list = createObjects(rs);
                return list.isEmpty() ? null : list.get(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public int insert(T t) {
        List<Field> fields = Stream.of(type.getDeclaredFields())
                .filter(f -> !f.getName().equalsIgnoreCase("id"))
                .collect(Collectors.toList());

        String fieldNames = fields.stream()
                .map(Field::getName)
                .collect(Collectors.joining(","));
        String placeholders = fields.stream()
                .map(f -> "?")
                .collect(Collectors.joining(","));

        String sql = "INSERT INTO " + tableName +
                " (" + fieldNames + ") VALUES (" + placeholders + ")";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            AtomicInteger idx = new AtomicInteger(1);
            fields.forEach(f -> {
                try {
                    f.setAccessible(true);
                    stmt.setObject(idx.getAndIncrement(), f.get(t));
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            });

            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public void update(T t) {

        Field idField;
        Object idValue;
        try {
            idField = type.getDeclaredField("id");
            idField.setAccessible(true);
            idValue = idField.get(t);
        } catch (Exception e) {
            throw new RuntimeException("Entitate fără câmp id!", e);
        }

        List<Field> fields = Stream.of(type.getDeclaredFields())
                .filter(f -> !f.getName().equalsIgnoreCase("id"))
                .collect(Collectors.toList());

        String setClause = fields.stream()
                .map(f -> f.getName() + " = ?")
                .collect(Collectors.joining(", "));

        String sql = "UPDATE " + tableName +
                " SET " + setClause +
                " WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            AtomicInteger idx = new AtomicInteger(1);
            fields.forEach(f -> {
                try {
                    f.setAccessible(true);
                    stmt.setObject(idx.getAndIncrement(), f.get(t));
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            });
            stmt.setObject(idx.getAndIncrement(), idValue);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM " + tableName + " WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private List<T> createObjects(ResultSet rs) throws Exception {
        List<T> list = new ArrayList<>();
        while (rs.next()) {
            T instance = type.getDeclaredConstructor().newInstance();
            for (PropertyDescriptor pd :
                    Introspector.getBeanInfo(type, Object.class).getPropertyDescriptors()) {

                Object value = rs.getObject(pd.getName());
                pd.getWriteMethod().invoke(instance, value);
            }
            list.add(instance);
        }
        return list;
    }
}
