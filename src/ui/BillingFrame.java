package ui;

import dao.BillDAO;
import dao.FoodDAO;
import model.Bill;
import model.FoodItem;
import model.OrderItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BillingFrame extends JFrame {

    private JComboBox<FoodItem> cmbFood;
    private JTextField txtQty;

    private JTable table;
    private DefaultTableModel model;

    private JLabel lblSubtotal;
    private JLabel lblGST;
    private JLabel lblTotal;

    private Bill bill;

    public BillingFrame() {

        bill = new Bill();

        setTitle("Billing");
        setSize(900,600);
        setLocationRelativeTo(null);

        initUI();

        loadFoodItems();

        setVisible(true);
    }

    private void initUI() {

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();

        cmbFood = new JComboBox<>();

        txtQty = new JTextField(5);

        JButton btnAdd = new JButton("Add Item");

        btnAdd.addActionListener(e -> addItem());

        topPanel.add(new JLabel("Food"));
        topPanel.add(cmbFood);
        topPanel.add(new JLabel("Qty"));
        topPanel.add(txtQty);
        topPanel.add(btnAdd);

        add(topPanel, BorderLayout.NORTH);

        String[] columns = {
                "ID",
                "Item",
                "Price",
                "Qty",
                "Amount"
        };

        model = new DefaultTableModel(columns,0);

        table = new JTable(model);

        add(new JScrollPane(table),
                BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setLayout(new GridLayout(5,1));

        lblSubtotal = new JLabel("Subtotal : ₹0");
        lblGST = new JLabel("GST : ₹0");
        lblTotal = new JLabel("Total : ₹0");

        JButton btnSave =
                new JButton("Save Bill");

        JButton btnPrint =
                new JButton("Print");

        btnSave.addActionListener(
                e -> saveBill()
        );

        btnPrint.addActionListener(
                e -> printBill()
        );

        bottom.add(lblSubtotal);
        bottom.add(lblGST);
        bottom.add(lblTotal);
        bottom.add(btnSave);
        bottom.add(btnPrint);

        add(bottom, BorderLayout.EAST);
    }

    private void loadFoodItems() {

        FoodDAO dao = new FoodDAO();

        List<FoodItem> foods =
                dao.getAllFoodItems();

        for(FoodItem item : foods){

            cmbFood.addItem(item);
        }
    }

    private void addItem() {

        FoodItem item =
                (FoodItem)cmbFood.getSelectedItem();

        if(item == null)
            return;

        int qty =
                Integer.parseInt(
                        txtQty.getText()
                );

        OrderItem orderItem =
                new OrderItem(item,qty);

        bill.addItem(orderItem);

        model.addRow(
                new Object[]{
                        item.getId(),
                        item.getName(),
                        item.getPrice(),
                        qty,
                        orderItem.getAmount()
                }
        );

        updateTotals();
    }

    private void updateTotals() {

        lblSubtotal.setText(
                "Subtotal : ₹" +
                        bill.getSubtotal()
        );

        lblGST.setText(
                "GST : ₹" +
                        bill.getGst()
        );

        lblTotal.setText(
                "Total : ₹" +
                        bill.getTotal()
        );
    }

    private void saveBill() {

        BillDAO dao = new BillDAO();

        if(dao.saveBill(bill)){

            JOptionPane.showMessageDialog(
                    this,
                    "Bill Saved"
            );

        }else{

            JOptionPane.showMessageDialog(
                    this,
                    "Failed"
            );
        }
    }

    private void printBill() {

        try {

            table.print();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}