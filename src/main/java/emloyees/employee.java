package emloyees;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class employee {

    private static String url = "jdbc:postgresql://localhost:5432/lpu";
    private static String user = "postgres";
    private static String password = "Pavan@123";
    private static Connection con;

    // ONE-TIME driver load & connection
    static {
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected");
            
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    // INSERT
    public static void saveEmployee() throws SQLException {
        Statement stm = con.createStatement();
        stm.execute(
            "insert into employee values (1,'ravi',50000,'ravi@lpu.com','95959')"
        );
        stm.close();
        System.out.println("Employee Inserted");
    }

    // UPDATE
    public static void updateEmployee() throws SQLException {
        Statement stm = con.createStatement();
        stm.execute(
            "update employee set name = 'lalsrivamsi' where id = 3"
        );
        stm.close();
        System.out.println("Employee Updated");
    }

    // DELETE
    public static void deleteEmployee() throws SQLException {
        Statement stm = con.createStatement();
        stm.execute(
            "delete from employee where id = 2"
        );
        stm.close();
        System.out.println("Employee Deleted");
    }

    // FETCH (SELECT)
    public static void fetchEmployees() throws SQLException {
        Statement stm = con.createStatement();
        ResultSet rs = stm.executeQuery("select * from employee");

        System.out.println("\nID  NAME   SALARY   EMAIL            PHONE");
        System.out.println("---------------------------------------------");

        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + "  " +
                rs.getString("name") + "  " +
                rs.getDouble("sal") + "  " +
                rs.getString("email") + "  " +
                rs.getString("phno")
            );
        }

        rs.close();
        stm.close();
    }

    public static void main(String[] args) {
        try {
//            saveEmployee();      // insert
//            updateEmployee();    // update
            fetchEmployees();    // fetch
//            deleteEmployee();    // delete
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
