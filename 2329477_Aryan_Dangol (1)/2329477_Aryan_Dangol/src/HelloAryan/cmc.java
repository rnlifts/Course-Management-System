package HelloAryan;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@SuppressWarnings("serial")
public class cmc extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private JComboBox<String> managementComboBox;

    private String studentName;
    private int studentId;
    
    public String getStudentName() {
        return studentName;
    }

    public int getStudentId() {
        return studentId;
    }

    public cmc() {
        setBackground(new Color(255, 255, 255));
        setForeground(new Color(255, 255, 0));
        setTitle("Course Management System");
        setSize(646, 407);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        usernameLabel.setBounds(25, 126, 143, 37);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        passwordLabel.setBounds(25, 192, 143, 37);

        usernameField = new JTextField();
        usernameField.setBounds(236, 130, 143, 37);
        passwordField = new JPasswordField();
        passwordField.setBounds(236, 196, 143, 37);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        roleLabel.setBounds(25, 258, 143, 37);

        String[] roles = {"Teacher", "Student", "Admin"};
        roleComboBox = new JComboBox<>(roles);
        roleComboBox.setBounds(236, 262, 143, 30);

        String[] managementOptions = {"IT", "Management"};
        managementComboBox = new JComboBox<>(managementOptions);
        managementComboBox.setBounds(236, 300, 143, 30);
        managementComboBox.setVisible(false);

        JButton signUpButton = new JButton("Sign Up");
        signUpButton.setBounds(236, 337, 143, 37);

        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                signUp();
            }
        });
        panel.setLayout(null);

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        JLabel label = new JLabel();
        label.setBounds(25, 320, 143, 37);
        panel.add(label);

        panel.add(roleLabel);
        panel.add(roleComboBox);
        panel.add(managementComboBox);
        panel.add(signUpButton);

        getContentPane().add(panel);

        JButton btnNewButton = new JButton("Login?");
        btnNewButton.setBounds(25, 320, 85, 21);
        panel.add(btnNewButton);

        JLabel lblNewLabel = new JLabel("Already have an account?");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 10));
        lblNewLabel.setBounds(25, 299, 143, 13);
        panel.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Course Management System");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 25));
        lblNewLabel_1.setBounds(159, 52, 393, 51);
        panel.add(lblNewLabel_1);

        btnNewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openLoginPage();
            }
        });

        roleComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if ("Student".equals(roleComboBox.getSelectedItem())) {
                    managementComboBox.setVisible(true);
                } else {
                    managementComboBox.setVisible(false);
                }
            }
        });

        setVisible(true);
    }

    private void openLoginPage() {
        dispose();
        new LoginPage();
    }

    private void signUp() {
        String username = usernameField.getText();
        char[] passwordChars = passwordField.getPassword();
        String password = new String(passwordChars);

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password.");
            return;
        }

        String role = (String) roleComboBox.getSelectedItem();
        String courses = "";

        if ("Student".equals(role)) {
            courses = (String) managementComboBox.getSelectedItem();
            studentName = username;
            studentId = generateRandomStudentId();
            insertDataIntoDatabase(username, password, role, courses);
            JOptionPane.showMessageDialog(this, "Sign up successful!");
            dispose();
            new enrollment(studentName, studentId);
        } else {
            insertDataIntoDatabase(username, password, role, courses);
            JOptionPane.showMessageDialog(this, "Sign up successful!");
            dispose();
            new LoginPage();
        }
    }

    private void insertDataIntoDatabase(String username, String password, String role, String courses) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "INSERT INTO users (username, password, role, courses, level, std_id) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, password);
                preparedStatement.setString(3, role);
                preparedStatement.setString(4, courses);

                preparedStatement.setInt(6, studentId);
                preparedStatement.setInt(5, 1);

                int affectedRows = preparedStatement.executeUpdate();

                if (affectedRows > 0) {
                    ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                    if (generatedKeys.next()) {
                        int userId = generatedKeys.getInt(1);

                        if ("Teacher".equals(role)) {
                            insertInstructorData(connection, userId, username);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error inserting data into the database.");
        }
    }

    private int generateRandomStudentId() {
        return (int) (Math.random() * 100000);
    }

    private void insertInstructorData(Connection connection, int userId, String instructorName) throws SQLException {
        String query = "INSERT INTO instructors (instructor_id, instructor_name, subject) VALUES (?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, userId);
            preparedStatement.setString(2, instructorName);
            preparedStatement.setString(3, "");
            preparedStatement.executeUpdate();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new cmc();
            }
        });
    }
}
