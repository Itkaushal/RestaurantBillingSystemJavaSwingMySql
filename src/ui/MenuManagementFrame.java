package ui;

import dao.FoodDAO;
import model.FoodItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MenuManagementFrame extends JFrame {

    private JTextField txtName;
    private JTextField txtCategory;
    private JTextField txtPrice;

    private JTable table;
    private DefaultTableModel model;

    private FoodDAO dao;

    public MenuManagementFrame() {

        dao = new FoodDAO();

        setTitle("Menu Management");
        setSize(800,500);
        setLocationRelativeTo(null);

        initUI();

        loadData();

        setVisible(true);
    }

    private void initUI() {

        setLayout(new BorderLayout());

        JPanel form = new JPanel();

        txtName = new JTextField(10);
        txtCategory = new JTextField(10);
        txtPrice = new JTextField(10);

        JButton btnAdd =
                new JButton("Add");

        JButton btnDelete =
                new JButton("Delete");

        btnAdd.addActionListener(
                e -> addFood()
        );

        btnDelete.addActionListener(
                e -> deleteFood()
        );

        form.add(new JLabel("Name"));
        form.add(txtName);

        form.add(new JLabel("Category"));
        form.add(txtCategory);

        form.add(new JLabel("Price"));
        form.add(txtPrice);

        form.add(btnAdd);
        form.add(btnDelete);

        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Name",
                        "Category",
                        "Price"
                },
                0
        );

        table = new JTable(model);

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );
    }

    private void loadData() {

        model.setRowCount(0);

        List<FoodItem> foods =
                dao.getAllFoodItems();

        for(FoodItem item : foods){

            model.addRow(
                    new Object[]{
                            item.getId(),
                            item.getName(),
                            item.getCategory(),
                            item.getPrice()
                    }
            );
        }
    }

    private void addFood() {

        FoodItem item =
                new FoodItem();

        item.setName(
                txtName.getText()
        );

        item.setCategory(
                txtCategory.getText()
        );

        item.setPrice(
                Double.parseDouble(
                        txtPrice.getText()
                )
        );

        dao.addFoodItem(item);

        loadData();
    }

    private void deleteFood() {

        int row =
                table.getSelectedRow();

        if(row == -1)
            return;

        int id =
                Integer.parseInt(
                        model.getValueAt(
                                row,
                                0
                        ).toString()
                );

        dao.deleteFoodItem(id);

        loadData();
    }
}