package ui;

import dao.BillDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SalesReportFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public SalesReportFrame() {

        setTitle("Sales Report");
        setSize(800,500);
        setLocationRelativeTo(null);

        initUI();

        loadReport();

        setVisible(true);
    }

    private void initUI() {

        model =
                new DefaultTableModel(
                        new String[]{
                                "Bill ID",
                                "Date",
                                "Subtotal",
                                "GST",
                                "Total"
                        },
                        0
                );

        table = new JTable(model);

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );
    }

    private void loadReport() {

        BillDAO dao =
                new BillDAO();

        List<String[]> report =
                dao.getSalesReport();

        for(String[] row : report){

            model.addRow(row);
        }
    }
}