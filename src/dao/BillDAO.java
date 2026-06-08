package dao;
import database.DBConnection;
import model.Bill;
import model.OrderItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillDAO {

    public boolean saveBill(Bill bill) {

        String billQuery =
                "INSERT INTO bills(subtotal,gst,total) VALUES(?,?,?)";

        String itemQuery =
                "INSERT INTO bill_items(bill_id,food_id,quantity,amount) VALUES(?,?,?,?)";

        try (
                Connection con =
                        DBConnection.getConnection()
        ) {

            con.setAutoCommit(false);

            PreparedStatement billPS =
                    con.prepareStatement(
                            billQuery,
                            Statement.RETURN_GENERATED_KEYS
                    );

            billPS.setDouble(
                    1,
                    bill.getSubtotal()
            );

            billPS.setDouble(
                    2,
                    bill.getGst()
            );

            billPS.setDouble(
                    3,
                    bill.getTotal()
            );

            billPS.executeUpdate();

            ResultSet generatedKeys =
                    billPS.getGeneratedKeys();

            int billId = 0;

            if (generatedKeys.next()) {

                billId =
                        generatedKeys.getInt(1);
            }

            PreparedStatement itemPS =
                    con.prepareStatement(itemQuery);

            for (OrderItem item : bill.getItems()) {

                itemPS.setInt(
                        1,
                        billId
                );

                itemPS.setInt(
                        2,
                        item.getFoodItem().getId()
                );

                itemPS.setInt(
                        3,
                        item.getQuantity()
                );

                itemPS.setDouble(
                        4,
                        item.getAmount()
                );

                itemPS.addBatch();
            }

            itemPS.executeBatch();

            con.commit();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public double getTodaySales() {

        String query =
                "SELECT SUM(total) totalSales FROM bills WHERE DATE(bill_date)=CURDATE()";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(query)
        ) {

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                return rs.getDouble("totalSales");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    public int getTotalBills() {

        String query =
                "SELECT COUNT(*) totalBills FROM bills";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(query)
        ) {

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                return rs.getInt("totalBills");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    public List<String[]> getSalesReport() {

        List<String[]> report =
                new ArrayList<>();

        String query =
                "SELECT * FROM bills ORDER BY bill_date DESC";

        try (
                Connection con =
                        DBConnection.getConnection();

                Statement st =
                        con.createStatement();

                ResultSet rs =
                        st.executeQuery(query)
        ) {

            while (rs.next()) {

                String[] row =
                        new String[]{
                                String.valueOf(rs.getInt("id")),
                                rs.getTimestamp("bill_date").toString(),
                                String.valueOf(rs.getDouble("subtotal")),
                                String.valueOf(rs.getDouble("gst")),
                                String.valueOf(rs.getDouble("total"))
                        };

                report.add(row);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return report;
    }
}