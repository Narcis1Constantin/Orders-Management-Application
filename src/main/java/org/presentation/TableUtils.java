package org.presentation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

/**
 * Utilitar care generează un JTable dintr-o listă generică de obiecte,
 * folosind reflecție și lambda-uri/Stream API pentru a extragă automat
 * câmpurile și valorile lor.
 */
public class TableUtils {
    /**
     * Creează un JTable cu coloane și rânduri bazate pe câmpurile obiectelor din listă.
     * Numele coloanelor sunt generate din numele atributelor clasei.
     *
     * @param <T>        tipul obiectelor din listă
     * @param objectList lista de obiecte din care se generează tabelul
     * @return JTable construit pe baza listei primite
     */
    public static <T> JTable creeazaTabelDinLista(List<T> objectList) {
        if (objectList == null || objectList.isEmpty()) {
            return new JTable();
        }

        Class<?> clazz = objectList.get(0).getClass();
        Field[] fields = clazz.getDeclaredFields();

        String[] columnNames = Arrays.stream(fields)
                .map(Field::getName)
                .toArray(String[]::new);

        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        objectList.stream()
                .map(item -> Arrays.stream(fields)
                        .peek(f -> f.setAccessible(true))
                        .map(f -> {
                            try {
                                return f.get(item);
                            } catch (IllegalAccessException ex) {
                                return "error";
                            }
                        })
                        .toArray())
                .forEach(model::addRow);

        return new JTable(model);
    }
}