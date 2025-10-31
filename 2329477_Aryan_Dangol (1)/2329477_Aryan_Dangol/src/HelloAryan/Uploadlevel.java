
package HelloAryan;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Uploadlevel {
    public JFrame frame;

    public Uploadlevel(String studentId) {
        // Initialize the frame
        frame = new JFrame("Upload Level");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Use a JPanel with FlowLayout for better organization
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        frame.getContentPane().add(panel);
        placeComponents(panel, studentId);

        // Make the frame visible
        frame.setVisible(true);
    }

    private void placeComponents(JPanel panel, String studentId) {
        // Display student ID
        JLabel studentIdLabel = new JLabel("Student ID: " + studentId);
        panel.add(studentIdLabel);

        // ComboBox with options 1, 2, 3
        String[] levelOptions = {"1", "2", "3"};
        JComboBox<String> levelComboBox = new JComboBox<>(levelOptions);
        panel.add(levelComboBox);

        // Button for upgrading
        JButton upgradeButton = new JButton("Upgrade");
        panel.add(upgradeButton);

        // Action listener for the upgrade button
        upgradeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Implement logic for upgrading based on the selected level
                String selectedLevel = (String) levelComboBox.getSelectedItem();
                updateLevel(studentId, selectedLevel);
                JOptionPane.showMessageDialog(frame, "Upgrading to Level " + selectedLevel);
            }
        });
    }

    // Update user level in the database
    private void updateLevel(String studentId, String selectedLevel) {
        String jdbcUrl = "jdbc:mysql://localhost:3306/cms_database";
        String username = "root";
        String password = "";

        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password)) {
            // Update the user's level in the database
            String updateQuery = "UPDATE users SET level = ? WHERE std_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(updateQuery)) {
                preparedStatement.setString(1, selectedLevel);
                preparedStatement.setString(2, studentId);
                preparedStatement.executeUpdate();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            // Handle the exception appropriately (logging, showing an error message, etc.)
        }
    }

   

    public void setVisible(boolean visible) {
        // Check if the frame is not null before invoking methods on it
        if (frame != null) {
            frame.setVisible(visible);
        }
    }

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            Uploadlevel uploadLevel = new Uploadlevel("123");
            uploadLevel.setVisible(true);
        });
    }
}
