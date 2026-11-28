package JDBCconnections;

import java.sql.*;
import java.util.Scanner;

public class SalesRevenueReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/sales_db";
        String user = "root";
        String password = "MT0322152007";

        try {
            // Establish database connection
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

            // 1. Display all sales records
            System.out.println("\n----- ALL SALES RECORDS -----");

            String selectQuery = "SELECT * FROM sales";

            PreparedStatement ps = con.prepareStatement(selectQuery);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    "Sale ID: " + rs.getInt("sale_id") +
                    " | Product: " + rs.getString("product_name") +
                    " | Quantity: " + rs.getInt("quantity") +
                    " | Amount: " + rs.getDouble("amount") +
                    " | Date: " + rs.getDate("sale_date")
                );
            }

            rs.close();
            ps.close();

            // 2. Calculate total revenue
            String totalQuery = "SELECT SUM(amount) AS total_revenue FROM sales";

            PreparedStatement ps2 = con.prepareStatement(totalQuery);
            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                System.out.println("\nTotal Revenue: " +
                    rs2.getDouble("total_revenue"));
            }

            rs2.close();
            ps2.close();

            // 3. Calculate average sales amount
            String avgQuery = "SELECT AVG(amount) AS average_sales FROM sales";

            PreparedStatement ps3 = con.prepareStatement(avgQuery);
            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                System.out.println("Average Sales Amount: " +
                    rs3.getDouble("average_sales"));
            }

            rs3.close();
            ps3.close();

            // 4. Find highest sales amount
            String maxQuery = "SELECT MAX(amount) AS highest_sales FROM sales";

            PreparedStatement ps4 = con.prepareStatement(maxQuery);
            ResultSet rs4 = ps4.executeQuery();

            if (rs4.next()) {
                System.out.println("Highest Sales Amount: " +
                    rs4.getDouble("highest_sales"));
            }

            rs4.close();
            ps4.close();

            // 5. Find lowest sales amount
            String minQuery = "SELECT MIN(amount) AS lowest_sales FROM sales";

            PreparedStatement ps5 = con.prepareStatement(minQuery);
            ResultSet rs5 = ps5.executeQuery();

            if (rs5.next()) {
                System.out.println("Lowest Sales Amount: " +
                    rs5.getDouble("lowest_sales"));
            }

            rs5.close();
            ps5.close();

            // 6. Count total transactions
            String countQuery = "SELECT COUNT(*) AS total_transactions FROM sales";

            PreparedStatement ps6 = con.prepareStatement(countQuery);
            ResultSet rs6 = ps6.executeQuery();

            if (rs6.next()) {
                System.out.println("Total Transactions: " +
                    rs6.getInt("total_transactions"));
            }

            rs6.close();
            ps6.close();

            // 7. Search sales by particular date
            System.out.print("\nEnter Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            String dateQuery =
                "SELECT * FROM sales WHERE sale_date = ?";

            PreparedStatement ps7 = con.prepareStatement(dateQuery);
            ps7.setDate(1, Date.valueOf(date));

            ResultSet rs7 = ps7.executeQuery();

            System.out.println("\n----- SALES ON " + date + " -----");

            boolean found = false;

            while (rs7.next()) {
                found = true;

                System.out.println(
                    "Sale ID: " + rs7.getInt("sale_id") +
                    " | Product: " + rs7.getString("product_name") +
                    " | Quantity: " + rs7.getInt("quantity") +
                    " | Amount: " + rs7.getDouble("amount") +
                    " | Date: " + rs7.getDate("sale_date")
                );
            }

            if (!found) {
                System.out.println("No sales found for this date.");
            }

            rs7.close();
            ps7.close();

            con.close();

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date! Enter date in YYYY-MM-DD format.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}