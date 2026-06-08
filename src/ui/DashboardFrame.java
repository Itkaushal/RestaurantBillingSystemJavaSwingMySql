package ui;

import dao.BillDAO;
import model.User;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private User user;

    private JLabel lblSales;
    private JLabel lblBills;

    public DashboardFrame(User user) {

        this.user = user;

        setTitle("Dashboard");
        setSize(800,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();

        loadDashboardData();

        setVisible(true);
    }

    private void initUI() {

        JPanel root =
                new JPanel(new BorderLayout());

        JPanel header =
                new JPanel();

        header.setBackground(
                new Color(33,150,243));

        JLabel title =
                new JLabel(
                        "Restaurant Billing Dashboard KP Group"
                );

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        header.add(title);

        root.add(header,BorderLayout.NORTH);

        JPanel center =
                new JPanel();

        center.setLayout(
                new GridLayout(
                        2,
                        2,
                        20,
                        20
                )
        );

        center.setBorder(
                BorderFactory.createEmptyBorder(
                        30,
                        30,
                        30,
                        30
                )
        );

        lblSales =
                createCard(
                        "Today's Sales",
                        "₹0"
                );

        lblBills =
                createCard(
                        "Total Bills",
                        "0"
                );

        JPanel salesCard =
                (JPanel) lblSales.getParent();

        JPanel billCard =
                (JPanel) lblBills.getParent();

        JButton btnBilling =
                new JButton(
                        "Open Billing"
                );

        btnBilling.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        btnBilling.addActionListener(
                e -> new BillingFrame()
        );

        JButton btnMenu =
                new JButton(
                        "Manage Menu"
                );

        btnMenu.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        btnMenu.addActionListener(
                e -> new MenuManagementFrame()
        );

        JButton btnReport =
                new JButton(
                        "Sales Report"
                );

        btnReport.addActionListener(
                e -> new SalesReportFrame()
        );

        JButton btnLogout =
                new JButton(
                        "Logout"
                );

        btnLogout.addActionListener(
                e -> {

                    dispose();

                    new LoginFrame();
                }
        );

        JPanel actions =
                new JPanel(
                        new GridLayout(
                                4,
                                1,
                                10,
                                10
                        )
                );

        actions.add(btnBilling);
        actions.add(btnMenu);
        actions.add(btnReport);
        actions.add(btnLogout);

        center.add(salesCard);
        center.add(billCard);
        center.add(actions);

        JPanel welcomeCard =
                new JPanel(
                        new BorderLayout()
                );

        JLabel welcome =
                new JLabel(
                        "Welcome " +
                                user.getUsername(),
                        SwingConstants.CENTER
                );

        welcome.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        welcomeCard.add(
                welcome,
                BorderLayout.CENTER
        );

        center.add(welcomeCard);

        root.add(center,
                BorderLayout.CENTER);

        add(root);
    }

    private JLabel createCard(
            String title,
            String value
    ) {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        panel.setBorder(
                BorderFactory.createLineBorder(
                        Color.GRAY,
                        1
                )
        );

        JLabel lblTitle =
                new JLabel(
                        title,
                        SwingConstants.CENTER
                );

        lblTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        JLabel lblValue =
                new JLabel(
                        value,
                        SwingConstants.CENTER
                );

        lblValue.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        panel.add(
                lblTitle,
                BorderLayout.NORTH
        );

        panel.add(
                lblValue,
                BorderLayout.CENTER
        );

        return lblValue;
    }

    private void loadDashboardData() {

        BillDAO billDAO =
                new BillDAO();

        double sales =
                billDAO.getTodaySales();

        int totalBills =
                billDAO.getTotalBills();

        lblSales.setText(
                "₹" +
                        String.format(
                                "%.2f",
                                sales
                        )
        );

        lblBills.setText(
                String.valueOf(
                        totalBills
                )
        );
    }
}