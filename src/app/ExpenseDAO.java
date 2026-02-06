package app;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;

public class ExpenseDAO {

    // CREATE
    public static void addExpense(
            LocalDate date,
            String category,
            double amount,
            String desc) {

        String sql =
          "INSERT INTO expenses(exp_date,category,amount,description) VALUES(?,?,?,?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
              con.prepareStatement(sql)
        ) {

            ps.setDate(1, Date.valueOf(date));
            ps.setString(2, category);
            ps.setDouble(3, amount);
            ps.setString(4, desc);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public static ArrayList<Expense> getAllExpenses() {

        ArrayList<Expense> list =
                new ArrayList<>();

        String sql = "SELECT * FROM expenses";

        try (
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                list.add(
                    new Expense(
                        rs.getInt("id"),
                        rs.getDate("exp_date")
                          .toLocalDate(),
                        rs.getString("category"),
                        rs.getDouble("amount"),
                        rs.getString("description")
                    )
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // UPDATE
    public static void updateExpense(
            int id,
            String cat,
            double amt,
            String desc) {

        String sql =
          "UPDATE expenses SET category=?,amount=?,description=? WHERE id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
              con.prepareStatement(sql)
        ) {

            ps.setString(1, cat);
            ps.setDouble(2, amt);
            ps.setString(3, desc);
            ps.setInt(4, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteExpense(int id) {

        String sql =
          "DELETE FROM expenses WHERE id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
              con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
