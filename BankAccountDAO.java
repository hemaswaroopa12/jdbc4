import java.sql.*;

public class BankAccountDAO {

    // INSERT ACCOUNT
    public void insertAccount(BankAccount a) {

        String sql = "INSERT INTO accounts(name, balance, account_type) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, a.getName());
            ps.setDouble(2, a.getBalance());
            ps.setString(3, a.getAccountType());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account Inserted Successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DISPLAY ACCOUNTS
    public void displayAccounts() {

        String sql = "SELECT * FROM accounts";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println("Account ID: " + rs.getInt("account_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Balance: " + rs.getDouble("balance"));
                System.out.println("Account Type: " + rs.getString("account_type"));

                System.out.println("-------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH ACCOUNT BY ID
    public void getAccountById(int accountId) {

        String sql = "SELECT * FROM accounts WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Account ID: " + rs.getInt("account_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Balance: " + rs.getDouble("balance"));
                System.out.println("Account Type: " + rs.getString("account_type"));

            } else {
                System.out.println("Account Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE ACCOUNT
    public void updateAccount(int accountId, double balance) {

        String sql = "UPDATE accounts SET balance = ? WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, balance);
            ps.setInt(2, accountId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account Updated Successfully!");
            } else {
                System.out.println("Account Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE ACCOUNT
    public void deleteAccount(int accountId) {

        String sql = "DELETE FROM accounts WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, accountId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account Deleted Successfully!");
            } else {
                System.out.println("Account Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}