package HelloAryan;



import java.awt.EventQueue;

import javax.swing.JButton;

import javax.swing.JComboBox;

import javax.swing.JFrame;

import javax.swing.JLabel;

import javax.swing.JOptionPane;

import javax.swing.JPanel;

import java.sql.*;



public class enrollment {



    private JFrame frame;

    private JComboBox<String> sectionComboBox;

    private JComboBox<String> moduleComboBox;

    private JButton btnEnroll;

    private JLabel name;

    private int studentId;



    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {

            try {

                cmc student = new cmc();

                enrollment window = new enrollment(student.getStudentName(), student.getStudentId());

                window.frame.setVisible(true);

            } catch (Exception e) {

                e.printStackTrace();

            }

        });

    }



    public enrollment(String studentName, int studentId) {

        this.studentId = studentId;

        initialize(studentName);

    }



    private void initialize(String studentName) {

        frame = new JFrame();

        frame.setBounds(100, 100, 613, 548);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        JPanel panel = new JPanel();

        frame.getContentPane().add(panel);

        placeComponents(panel);



        name = new JLabel(studentName);

        name.setBounds(30, 27, 200, 13);

        panel.add(name);



        JLabel id = new JLabel("Student ID: " + studentId);

        id.setBounds(30, 50, 200, 13);

        panel.add(id);



        frame.setVisible(true);

    }



    private void placeComponents(JPanel panel) {

        panel.setLayout(null);



        JLabel lblSelectSection = new JLabel("Select Section");

        lblSelectSection.setBounds(30, 100, 100, 25);

        panel.add(lblSelectSection);



        sectionComboBox = new JComboBox<>();

        sectionComboBox.addItem("IT");

        sectionComboBox.addItem("Management");

        sectionComboBox.setBounds(150, 100, 150, 25);

        sectionComboBox.addActionListener(e -> updateModuleComboBox());

        panel.add(sectionComboBox);



        JLabel lblSelectModule = new JLabel("Select Module");

        lblSelectModule.setBounds(30, 150, 100, 25);

        panel.add(lblSelectModule);



        moduleComboBox = new JComboBox<>();

        moduleComboBox.setBounds(150, 150, 150, 25);

        panel.add(moduleComboBox);



        btnEnroll = new JButton("Enroll");

        btnEnroll.setBounds(150, 200, 150, 30);

        btnEnroll.addActionListener(e -> enrollButtonClicked());

        btnEnroll.setEnabled(false); // Disabled by default

        panel.add(btnEnroll);

    }



    private void updateModuleComboBox() {

        String selectedSection = (String) sectionComboBox.getSelectedItem();

        moduleComboBox.removeAllItems(); // Clear existing items



        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cms_database", "root", "")) {

            String query = "SELECT course_name FROM courses WHERE type = ?";

            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {

                preparedStatement.setString(1, selectedSection);



                try (ResultSet resultSet = preparedStatement.executeQuery()) {

                    while (resultSet.next()) {

                        String courseName = resultSet.getString("course_name");

                        moduleComboBox.addItem(courseName);

                    }

                }

            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(frame, "Error fetching module data from the database.");

        }



        btnEnroll.setEnabled(true); // Enable the button once a section is selected

    }



    private void enrollButtonClicked() {

        String selectedSection = (String) sectionComboBox.getSelectedItem();

        String selectedModule = (String) moduleComboBox.getSelectedItem();

        

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cms_database", "root", "")) {

            String insertQuery = "INSERT INTO students (student_id, student_name, course, module, Grade) VALUES (?, ?, ?, ?, NULL)";

            try (PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setInt(1, studentId);

                preparedStatement.setString(2, name.getText());

                preparedStatement.setString(3, selectedSection);

                preparedStatement.setString(4, selectedModule);



                int rowsAffected = preparedStatement.executeUpdate();



                if (rowsAffected > 0) {

                    JOptionPane.showMessageDialog(frame, "Enrollment successful!");
                    new LoginPage();

                } else {

                    JOptionPane.showMessageDialog(frame, "Error enrolling student.");

                }

            }

        } catch (SQLException ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(frame, "Error connecting to the database.");

        }

    }

}

