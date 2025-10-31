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
public class LoginPage extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private JTextField idfield;

    // Add this variable to store the student ID
    private int studentId;

    public LoginPage() {
        setTitle("Login");
        setSize(522, 473);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        usernameLabel.setBounds(10, 174, 143, 37);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        passwordLabel.setBounds(10, 249, 143, 37);

        usernameField = new JTextField();
        usernameField.setBounds(155, 174, 143, 37);
        passwordField = new JPasswordField();
        passwordField.setBounds(155, 249, 143, 37);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        roleLabel.setBounds(10, 320, 143, 37);

        String[] roles = {"Teacher", "Student", "Admin"};
        roleComboBox = new JComboBox<>(roles);
        roleComboBox.setBounds(155, 320, 143, 30);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(155, 380, 133, 18);

        JButton signUpButton = new JButton("Sign Up");
        signUpButton.setBounds(22, 405, 85, 21);

        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openSignUpPage();
            }
        });

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });
        panel.setLayout(null);

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(roleLabel);
        panel.add(roleComboBox);
        panel.add(loginButton);
        panel.add(signUpButton);

        getContentPane().add(panel);

        JLabel lblNewLabel = new JLabel("Don't have an account?");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 10));
        lblNewLabel.setBounds(10, 381, 133, 13);
        panel.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("Course Management System");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblNewLabel_1.setBounds(89, 42, 376, 60);
        panel.add(lblNewLabel_1);

        JLabel id = new JLabel("Id");
        id.setBounds(340, 335, 45, 13);
        panel.add(id);

        idfield = new JTextField();
        idfield.setBounds(369, 332, 96, 19);
        panel.add(idfield);
        idfield.setColumns(10);

        setVisible(true);
    }

    private void openSignUpPage() {
        dispose(); // Close the current window
        new cmc(); // Open the Sign Up page
    }

    private void login() {
        String enteredUsername = usernameField.getText();
        char[] enteredPasswordChars = passwordField.getPassword();
        String enteredPassword = new String(enteredPasswordChars);
        String selectedRole = (String) roleComboBox.getSelectedItem();

        // Code to check the credentials from the database
        if (checkCredentials(enteredUsername, enteredPassword, selectedRole)) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            if ("Student".equals(selectedRole)) {
                openStudentDashboard(enteredUsername, studentId); // Pass studentId
            } else if ("Admin".equals(selectedRole)) {
                openAdminDashboard();
            } else if ("Teacher".equals(selectedRole)) {
                openTeacherDashboard();
            }
            dispose(); // Close the current window
        } else {
            JOptionPane.showMessageDialog(this, "Login failed. Invalid username, password, or role.");
        }
    }

    private void openStudentDashboard(String loggedInUsername, int studentId) {
        new student(loggedInUsername, studentId); // Open the Student Dashboard
    } // Pass the studentId to the Student Dashboard
    

    private void openAdminDashboard() {
        new adminDashboard(); // Open the Admin Dashboard
    }

    private void openTeacherDashboard() {
        new teacherDashboard(); // Open the Teacher Dashboard
    }

    // Modify the checkCredentials method
    private boolean checkCredentials(String enteredUsername, String enteredPassword, String selectedRole) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "SELECT * FROM users WHERE username = ? AND password = ? AND role = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, enteredUsername);
                preparedStatement.setString(2, enteredPassword);
                preparedStatement.setString(3, selectedRole);

                ResultSet resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    // If the user is a student, fetch and store the student ID
                    if ("Student".equals(selectedRole)) {
                        studentId = resultSet.getInt("std_id");
                    }
                    return true; // Return true if a matching user is found
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginPage();
            }
        });
    }
}
