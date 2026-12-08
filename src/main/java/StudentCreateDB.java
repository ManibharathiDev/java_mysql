import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentCreateDB {

    public static void main(String[] args){
        //INSERT INTO `tbl_student` (`rollNumber`, `department`, `studName`, `studAddress`, `studAge`)
        // VALUES ('13', '2', 'Ramya', 'CHENNAI', '26');

        String URL = "jdbc:mysql://localhost:3306/db_college";

        String USER = "root";

        String PASSWORD = "manibharathi";

        try {
            Connection connection = DriverManager.getConnection(URL,USER,PASSWORD);

            String insertQuery = "INSERT INTO `tbl_student` (`rollNumber`, `department`, `studName`, `studAddress`, `studAge`) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement statement = connection.prepareStatement(insertQuery);

            statement.setInt(1,16);
            statement.setInt(2,2);
            statement.setString(3,"Sangavi");
            statement.setString(4,"Karanataga");
            statement.setInt(5,29);

            int rows = statement.executeUpdate();

            System.out.println("Inserted "+rows);

            System.out.println("Student recode inserted successfully");

        } catch (SQLException e) {

            System.out.println("Not inserted. Please recheck your query "+e.getMessage());

            //throw new RuntimeException(e);
        }

    }

}
