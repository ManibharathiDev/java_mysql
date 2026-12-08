import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentUpdateDB {

    public static void main(String[] args){
        String URL = "jdbc:mysql://localhost:3306/db_college";

        String USER = "root";

        String PASSWORD = "manibharathi";

        //UPDATE `db_college`.`tbl_student` SET `studAge` = '35' WHERE (`rollNumber` = '14');

        try {
            Connection connection = DriverManager.getConnection(URL,USER,PASSWORD);

            String updateQuery = "UPDATE `tbl_student` SET `studAge` = ? WHERE (`rollNumber` = ?)";

            int age = 45;
            int rollNumber = 2;

            PreparedStatement statement = connection.prepareStatement(updateQuery);

            statement.setInt(1,age);
            statement.setInt(2,rollNumber);

            statement.executeUpdate();

            System.out.println("Updated Successfully");


        } catch (SQLException e) {
//            throw new RuntimeException(e);
            System.out.println("Error in updation "+e.getMessage());
        }

    }

}
