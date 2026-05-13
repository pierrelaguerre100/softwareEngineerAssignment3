import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GradeGUI extends JFrame {

    // Text fields
    JTextField studentIDField;
    JTextField firstNameField;
    JTextField lastNameField;
    JTextField midtermGradeField;

    // Buttons
    JButton addButton;
    JButton removeButton;
    JButton updateButton;
    JButton printButton;
    
    //SQL variables
    Connection conn;
    Statement statement;

    public GradeGUI() {

        // Window title
        setTitle("myCWU Official Grades");

        // Window size
        setSize(720, 560);

        // Close program when X pressed
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // No automatic layout
        setLayout(null);

       
        // LABELS

        JLabel studentIDLabel = new JLabel("Student ID");
        studentIDLabel.setBounds(150, 180, 100, 30);
        add(studentIDLabel);

        JLabel firstNameLabel = new JLabel("First Name");
        firstNameLabel.setBounds(150, 240, 100, 30);
        add(firstNameLabel);

        JLabel lastNameLabel = new JLabel("Last Name");
        lastNameLabel.setBounds(150, 300, 100, 30);
        add(lastNameLabel);

        JLabel gradeLabel = new JLabel("Final Grade");
        gradeLabel.setBounds(150, 360, 100, 30);
        add(gradeLabel);

       
        // TEXT FIELDS

        studentIDField = new JTextField();
        studentIDField.setBounds(300, 180, 150, 35);
        add(studentIDField);

        firstNameField = new JTextField();
        firstNameField.setBounds(300, 240, 150, 35);
        add(firstNameField);

        lastNameField = new JTextField();
        lastNameField.setBounds(300, 300, 150, 35);
        add(lastNameField);

        midtermGradeField = new JTextField();
        midtermGradeField.setBounds(300, 360, 150, 35);
        add(midtermGradeField);

        
        // BUTTONS

        addButton = new JButton("Add");
        addButton.setBounds(70, 470, 120, 40);
        add(addButton);

        removeButton = new JButton("Remove");
        removeButton.setBounds(210, 470, 120, 40);
        add(removeButton);

        updateButton = new JButton("Update");
        updateButton.setBounds(350, 470, 120, 40);
        add(updateButton);

        printButton = new JButton("Print Table");
        printButton.setBounds(490, 470, 140, 40);
        add(printButton);
        
        addButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String studentID = studentIDField.getText();

                    String firstName = firstNameField.getText();

                    String lastName = lastNameField.getText();

                    String midtermGrade = midtermGradeField.getText();

                    String query =
                            "INSERT INTO 380_grades VALUES (" +
                                    studentID + ", '" +
                                    firstName + "', '" +
                                    lastName + "', " +
                                    midtermGrade + ")";

                    statement.executeUpdate(query);

                    System.out.println("Student Added!");

                }
                catch (Exception ex) {

                    ex.printStackTrace();

                }

            }

        });
        
        
        removeButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String studentID = studentIDField.getText();

                    if(studentID.equals("")) {

                        System.out.println("Enter Student ID");

                    }
                    else {

                        String query =
                                "DELETE FROM 380_grades WHERE studentID = "
                                        + studentID;

                        statement.executeUpdate(query);

                        System.out.println("Student Removed!");

                    }

                    System.out.println("Student Removed!");

                }
                catch (Exception ex) {

                    ex.printStackTrace();

                }

            }

        });
        
        updateButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String studentID = studentIDField.getText();

                    String firstName = firstNameField.getText();

                    String lastName = lastNameField.getText();

                    String midtermGrade = midtermGradeField.getText();

                    if(studentID.equals("")) {

                        System.out.println("Enter Student ID");

                    }
                    else {

                        String query =
                                "UPDATE 380_grades SET " +
                                "firstName = '" + firstName + "', " +
                                "lastName = '" + lastName + "', " +
                                "midtermGrade = " + midtermGrade +
                                " WHERE studentID = " + studentID;

                        statement.executeUpdate(query);

                        System.out.println("Student Updated!");

                    }

                }
                catch (Exception ex) {

                    ex.printStackTrace();

                }

            }

        });
        
        printButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    String query = "SELECT * FROM 380_grades";

                    ResultSet result = statement.executeQuery(query);

                    while(result.next()) {

                        System.out.println(

                                result.getString("studentID") + " " +

                                result.getString("firstName") + " " +

                                result.getString("lastName") + " " +

                                result.getString("midtermGrade")

                        );

                    }

                }
                catch (Exception ex) {

                    ex.printStackTrace();

                }

            }

        });
        
     // call connect
        connect();

        // Make window visible
        setVisible(true);
        
        
    }
    
    public void connect() {

        try {

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/school",
                    "root",
                    "Unbreakable1000!"
            );

            statement = conn.createStatement();

            System.out.println("Connected!");

        }
        catch (Exception e) {

            e.printStackTrace();

        }

    }
}