import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteDB {
    public static void main(String[] args){
        String URL = "jdbc:mysql://localhost:3306/db_college";

        String USER = "root";

        String PASSWORD = "manibharathi";

        //UPDATE `db_college`.`tbl_student` SET `studAge` = '35' WHERE (`rollNumber` = '14');

        try {
            Connection connection = DriverManager.getConnection(URL,USER,PASSWORD);

            String updateQuery = "DELETE FROM `tbl_student` WHERE (`rollNumber` = ?);";

            int rollNumber = 2;

            PreparedStatement statement = connection.prepareStatement(updateQuery);


            statement.setInt(1,rollNumber);

            statement.executeUpdate();

            System.out.println("Deleted Successfully");


        } catch (SQLException e) {
//            throw new RuntimeException(e);
            System.out.println("Error in deletion "+e.getMessage());
        }
    }
}
