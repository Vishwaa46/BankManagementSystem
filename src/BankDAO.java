import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class BankDAO {

    Connection con = DBConnection.getConnection();
  

   // CREATE ACCOUNT

   public void deposit(int accNo, double amount) {

    try {

        String sql =
        "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";

        PreparedStatement ps =
        con.prepareStatement(sql);

        ps.setDouble(1, amount);
        ps.setInt(2, accNo);

        int rows = ps.executeUpdate();

        if(rows > 0) {
            System.out.println("Amount Deposited");
        }

    } catch(Exception e) {
        System.out.println(e);
    }
}

 // DEPOSIT METHOD
 
    public void deposit1(int accNo, double amount) {

    try {

        String sql =
        "UPDATE accounts SET balance = balance + ? WHERE account_no = ?";

        PreparedStatement ps =
        con.prepareStatement(sql);

        ps.setDouble(1, amount);
        ps.setInt(2, accNo);

        int rows = ps.executeUpdate();

        if(rows > 0) {

            System.out.println("Amount Deposited");
        }

    } catch(Exception e) {

        System.out.println(e);
    }
}
  //WITHDRAW


  public void withdraw(int accNo, double amount) {

    try {

        String sql =
        "UPDATE accounts SET balance = balance - ? WHERE account_no = ?";

        PreparedStatement ps =
        con.prepareStatement(sql);

        ps.setDouble(1, amount);
        ps.setInt(2, accNo);

        int rows = ps.executeUpdate();

        if(rows > 0) {

            System.out.println("Amount Withdrawn");
        }

    } catch(Exception e) {

        System.out.println(e);
    }
}

  //BALANCE ENQUIRY

  

public void checkBalance(int accNo) {

    try {

        String sql =
        "SELECT balance FROM accounts WHERE account_no = ?";

        PreparedStatement ps =
        con.prepareStatement(sql);

        ps.setInt(1, accNo);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            System.out.println(
            "Balance = " + rs.getDouble("balance"));
        }

    } catch(Exception e) {

        System.out.println(e);
    }
}

    public void createAccount(int accNo, String name,
                              double balance, int pin) {

        try {

            String sql =
            "INSERT INTO accounts VALUES(?,?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setInt(1, accNo);
            ps.setString(2, name);
            ps.setDouble(3, balance);
            ps.setInt(4, pin);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Account Created");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
