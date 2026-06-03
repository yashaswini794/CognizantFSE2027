import java.sql.*;

public class TransactionDemo {

    public static void main(String[] args) {

        try {

            Connection con =
                    DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankdb",
                    "root",
                    "password");

            con.setAutoCommit(false);

            PreparedStatement debit =
                    con.prepareStatement(
                    "UPDATE accounts SET balance=balance-? WHERE id=?");

            PreparedStatement credit =
                    con.prepareStatement(
                    "UPDATE accounts SET balance=balance+? WHERE id=?");

            debit.setDouble(1, 1000);
            debit.setInt(2, 1);

            credit.setDouble(1, 1000);
            credit.setInt(2, 2);

            debit.executeUpdate();
            credit.executeUpdate();

            con.commit();

            System.out.println("Transaction Successful");

        } catch(Exception e) {

            System.out.println("Transaction Failed");
        }
    }
}