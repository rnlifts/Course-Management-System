package HelloAryan;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Collections;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class NewModuleEnroll {
    private JFrame frame;
    private JComboBox<String> courseComboBox;
    private JPanel panel_1;

    /**
     * @wbp.parser.entryPoint
     */
    public NewModuleEnroll(int studentId) {
        // Initialize the frame
        frame = new JFrame("Course Enrollment");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Use a JPanel with FlowLayout for better organization
        panel_1 = new JPanel();
        frame.getContentPane().add(panel_1);
        placeComponents(panel_1, studentId);

        JLabel lblNewLabel = new JLabel("Select New Module :");
        lblNewLabel.setBounds(10, 46, 130, 13);
        panel_1.add(lblNewLabel);

        JButton enrollButton = new JButton("Enroll");
        enrollButton.setBounds(207, 82, 85, 21);
        panel_1.add(enrollButton);

        // Action listener for the enroll button
        enrollButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Implement logic for enrolling in the selected course
                enrollInCourse(studentId);
                JOptionPane.showMessageDialog(frame, "Enrolled in the selected course.");

                // Additional logic if needed after enrollment
            }
        });

        // Make the frame visible
        frame.setVisible(true);
    }

    // Fetch courses based on user's level and set them in the JComboBox
    private void fetchAndSetCourses(int studentId) {
        courseComboBox.removeAllItems();  // Clear existing items

        String jdbcUrl = "jdbc:mysql://localhost:3306/cms_database";
        String username = "root";
        String password = "";

        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password)) {
            // Fetch user's level and courses from the users table
            String fetchUserQuery = "SELECT level, courses FROM users WHERE std_id = ?";
            try (PreparedStatement userStatement = connection.prepareStatement(fetchUserQuery)) {
                userStatement.setInt(1, studentId);

                try (var userResultSet = userStatement.executeQuery()) {
                    if (userResultSet.next()) {
                        String userLevel = userResultSet.getString("level");
                        String userCourses = userResultSet.getString("courses");

                        // Split the courses into an array
                        String[] coursesArray = userCourses.split(",");

                        // Create placeholders for the IN clause
                        String placeholders = String.join(",", Collections.nCopies(coursesArray.length, "?"));

                        // Fetch courses based on user's level and courses
                        String fetchCoursesQuery = "SELECT course_name FROM courses WHERE level = ? AND type IN (" + placeholders + ")";
                        try (PreparedStatement coursesStatement = connection.prepareStatement(fetchCoursesQuery)) {
                            coursesStatement.setString(1, userLevel);

                            // Set values for placeholders
                            for (int i = 0; i < coursesArray.length; i++) {
                                coursesStatement.setString(i + 2, coursesArray[i]);
                            }

                            try (var coursesResultSet = coursesStatement.executeQuery()) {
                                while (coursesResultSet.next()) {
                                    String courseName = coursesResultSet.getString("course_name");
                                    courseComboBox.addItem(courseName);
                                }
                            }
                        }
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            // Handle the exception appropriately (logging, showing an error message, etc.)
        }
    }

    // Enroll in the selected course
    private void enrollInCourse(int studentId) {
        String selectedCourse = (String) courseComboBox.getSelectedItem();

        String jdbcUrl = "jdbc:mysql://localhost:3306/cms_database";
        String username = "root";
        String password = "";

        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password)) {
            // Update the "module" column in the "students" table
            String enrollQuery = "UPDATE students SET module = ? WHERE student_id = ?";
            try (var preparedStatement = connection.prepareStatement(enrollQuery)) {
                preparedStatement.setString(1, selectedCourse);
                preparedStatement.setInt(2, studentId);
                preparedStatement.executeUpdate();
            }

            // Set the "Grade" to NULL for the corresponding "student_id"
            String setGradeToNullQuery = "UPDATE students SET Grade = NULL WHERE student_id = ?";
            try (var preparedStatement = connection.prepareStatement(setGradeToNullQuery)) {
                preparedStatement.setInt(1, studentId);
                preparedStatement.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            // Handle the exception appropriately (logging, showing an error message, etc.)
        }
    }

    private void placeComponents(JPanel panel, int studentId) {
        panel_1.setLayout(null);
        // Display student ID
        JLabel studentIdLabel = new JLabel("Student ID: " + studentId);
        studentIdLabel.setBounds(5, 9, 207, 13);
        panel.add(studentIdLabel);

        // Fetch and set courses based on user's level and courses
        courseComboBox = new JComboBox<>();
        courseComboBox.setBounds(127, 82, 70, 21);
        fetchAndSetCourses(studentId);
        panel.add(courseComboBox);
    }

    public void setFrameVisible(boolean visible) {
        // Check if the frame is not null before invoking methods on it
        if (frame != null) {
            frame.setVisible(visible);
        }
    }

    public static void main(String[] args) {
        // Example usage
        SwingUtilities.invokeLater(() -> {
            NewModuleEnroll newModuleEnroll = new NewModuleEnroll(123);  // Pass an int, not a String
            newModuleEnroll.setFrameVisible(true);
        });
    }
}
