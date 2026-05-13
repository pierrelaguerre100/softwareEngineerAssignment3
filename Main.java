import java.sql.Connection;
import java.sql.DriverManager;


public class Main {
	public static void main(String[] args) {

      /*try {

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/school",
                    "root",
                    "Unbreakable1000!"
            );

            System.out.println("Connected to database!");

        } catch (Exception e) {
            e.printStackTrace();
        }
        */
        
		
		new GradeGUI();

    }

}
