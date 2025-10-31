package HelloAryan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class teacherDashboard {
    private JTabbedPane tabbedPane;
    private JFrame frame;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                teacherDashboard window = new teacherDashboard();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * @wbp.parser.entryPoint
     */
    public teacherDashboard() {
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(240, 240, 240));
        frame.setBounds(100, 100, 977, 777);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        // Initialize tabbedPane before using it
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(297, 305, 617, 341);
        frame.getContentPane().add(tabbedPane);

        // Now you can use tabbedPane
        tabbedPane.addTab("Grade", null, createGradingPanel(), null);
        frame.setVisible(true);

        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 250, 740);
        panel.setBackground(new Color(128, 128, 128));
        frame.getContentPane().add(panel);
        panel.setLayout(null);

        JLabel courseLabel = new JLabel("Course Management System");
        courseLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        courseLabel.setBounds(21, 72, 208, 44);
        panel.add(courseLabel);

        JButton Courses = new JButton("Courses");
        Courses.setFont(new Font("Tahoma", Font.BOLD, 15));
        Courses.addActionListener(e -> openCoursesDashboard1());
        Courses.setBounds(48, 235, 137, 50);
        panel.add(Courses);

        JButton Tutors = new JButton("Tutors");
        Tutors.setFont(new Font("Tahoma", Font.BOLD, 15));
        Tutors.addActionListener(e -> openTutorsDashboard1());
        Tutors.setBounds(48, 313, 137, 50);
        panel.add(Tutors);

        JButton btnNewButton = new JButton("Students");
        btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnNewButton.addActionListener(e -> openStudentsDashboard());
        btnNewButton.setBounds(48, 397, 137, 50);
        panel.add(btnNewButton);

        JButton grade = new JButton("Grade");
        grade.setFont(new Font("Tahoma", Font.BOLD, 15));
        grade.addActionListener(e -> openGradingPanel());
        grade.setBounds(48, 485, 137, 50);
        panel.add(grade);

        JButton Settings = new JButton("Settings");
        Settings.setFont(new Font("Tahoma", Font.BOLD, 15));
        Settings.addActionListener(e -> {
            // Implement the action for Settings tab
        });
        Settings.setBounds(51, 570, 134, 44);
        panel.add(Settings);
        
        JLabel lblNewLabel_6 = new JLabel("Teacher Dashboard");
        lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblNewLabel_6.setBounds(48, 150, 165, 13);
        panel.add(lblNewLabel_6);

        JLabel Dashboard = new JLabel("Dashboard");
        Dashboard.setBounds(260, 10, 183, 83);
        Dashboard.setFont(new Font("Tahoma", Font.BOLD, 20));
        Dashboard.setForeground(new Color(0, 0, 0));
        frame.getContentPane().add(Dashboard);

        JPanel panel_1 = new JPanel();
        panel_1.setBounds(270, 103, 165, 126);
        panel_1.setBackground(new Color(0, 255, 64));
        frame.getContentPane().add(panel_1);
        panel_1.setLayout(null);

        JLabel lblNewLabel = new JLabel("Total Teachers");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNewLabel.setBounds(28, 20, 108, 13);
        panel_1.add(lblNewLabel);

        JLabel lblNewLabel_3 = new JLabel("5");
        lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblNewLabel_3.setBounds(66, 53, 60, 49);
        panel_1.add(lblNewLabel_3);

        JPanel panel_2 = new JPanel();
        panel_2.setBounds(521, 103, 165, 126);
        panel_2.setBackground(new Color(0, 255, 64));
        frame.getContentPane().add(panel_2);
        panel_2.setLayout(null);

        JLabel lblNewLabel_1 = new JLabel("Total Courses");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNewLabel_1.setBounds(34, 21, 98, 13);
        panel_2.add(lblNewLabel_1);

        JLabel lblNewLabel_4 = new JLabel("2");
        lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblNewLabel_4.setBounds(66, 73, 45, 13);
        panel_2.add(lblNewLabel_4);

        JPanel panel_3 = new JPanel();
        panel_3.setBounds(749, 103, 165, 126);
        panel_3.setBackground(new Color(0, 255, 64));
        frame.getContentPane().add(panel_3);
        panel_3.setLayout(null);

        JLabel lblNewLabel_2 = new JLabel("Total Students");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNewLabel_2.setBounds(23, 22, 110, 13);
        panel_3.add(lblNewLabel_2);

        JLabel lblNewLabel_5 = new JLabel("5");
        lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblNewLabel_5.setBounds(63, 74, 45, 13);
        panel_3.add(lblNewLabel_5);

        JPanel panel_4 = createTabOnePanel();
        tabbedPane.addTab("Students", null, panel_4, null);

        JPanel panel_7 = createTutorsPanel();
        tabbedPane.addTab("Tutors", null, panel_7, null);

        JPanel panel_6 = createCoursesPanel();
        tabbedPane.addTab("Courses", null, panel_6, null);

        frame.setVisible(true);
    }

    private void openCoursesDashboard1() {
        tabbedPane.setSelectedIndex(3);
    }

    private void openTutorsDashboard1() {
        tabbedPane.setSelectedIndex(2);
    }

    private void openStudentsDashboard() {
        tabbedPane.setSelectedIndex(1);
    }

    private void openGradingPanel() {
        tabbedPane.setSelectedIndex(0);
    }

    private JPanel createTabOnePanel() {
        JPanel panel = new JPanel();
        DefaultTableModel studentCoursesTableModel = new DefaultTableModel();
        studentCoursesTableModel.addColumn("Student ID");
        studentCoursesTableModel.addColumn("Student Name");
        studentCoursesTableModel.addColumn("Courses");
        panel.setLayout(null);

        JTable table = new JTable(studentCoursesTableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 21, 612, 272);
        panel.add(scrollPane);

        JButton btnFetchStudentCourses = new JButton("Fetch Student Courses");
        btnFetchStudentCourses.setBounds(0, 293, 612, 21);
        btnFetchStudentCourses.addActionListener(e -> showStudentCoursesFromDatabase(studentCoursesTableModel));
        panel.add(btnFetchStudentCourses);

        return panel;
    }

    private void showStudentCoursesFromDatabase(DefaultTableModel model) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "SELECT std_id, username, courses FROM users WHERE role = 'Student'";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query);
                 ResultSet resultSet = preparedStatement.executeQuery()) {

                model.setRowCount(0);

                while (resultSet.next()) {
                    int studentId = resultSet.getInt("std_id");
                    String studentName = resultSet.getString("username");
                    String courses = resultSet.getString("courses");
                    model.addRow(new Object[]{studentId, studentName, courses});
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error fetching student course data from the database.");
        }
    }

    private JPanel createTutorsPanel() {
        JPanel panel = new JPanel();
        DefaultTableModel tutorsTableModel = new DefaultTableModel();
        tutorsTableModel.addColumn("Instructor ID");
        tutorsTableModel.addColumn("Instructor Name");
        tutorsTableModel.addColumn("Subject");
        panel.setLayout(null);

        JTable table = new JTable(tutorsTableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 21, 612, 272);
        panel.add(scrollPane);

        JButton btnFetchTutors = new JButton("Fetch Tutors");
        btnFetchTutors.setBounds(0, 293, 612, 21);
        btnFetchTutors.addActionListener(e -> showTutorsFromDatabase(tutorsTableModel));
        panel.add(btnFetchTutors);

        return panel;
    }

    private void showTutorsFromDatabase(DefaultTableModel model) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "SELECT instructor_id, instructor_name, subject FROM instructors";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query);
                 ResultSet resultSet = preparedStatement.executeQuery()) {

                model.setRowCount(0);

                while (resultSet.next()) {
                    int instructorId = resultSet.getInt("instructor_id");
                    String instructorName = resultSet.getString("instructor_name");
                    String subject = resultSet.getString("subject");
                    model.addRow(new Object[]{instructorId, instructorName, subject});
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error fetching tutor data from the database.");
        }
    }

    private JPanel createCoursesPanel() {
        JPanel panel = new JPanel();
        DefaultTableModel coursesTableModel = new DefaultTableModel();
        coursesTableModel.addColumn("Course ID");
        coursesTableModel.addColumn("Course Name");
        coursesTableModel.addColumn("Level");
        panel.setLayout(null);

        JTable table = new JTable(coursesTableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 21, 612, 272);
        panel.add(scrollPane);

        JButton btnFetchCourses = new JButton("Fetch Courses");
        btnFetchCourses.setBounds(0, 293, 612, 21);
        btnFetchCourses.addActionListener(e -> showCoursesFromDatabase(coursesTableModel));
        panel.add(btnFetchCourses);

        return panel;
    }

    private void showCoursesFromDatabase(DefaultTableModel model) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "SELECT course_id, course_name, level FROM courses";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query);
                 ResultSet resultSet = preparedStatement.executeQuery()) {

                model.setRowCount(0);

                while (resultSet.next()) {
                    int courseId = resultSet.getInt("course_id");
                    String courseName = resultSet.getString("course_name");
                    int level = resultSet.getInt("level");
                    model.addRow(new Object[]{courseId, courseName, level});
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error fetching course data from the database.");
        }
    }

  

    private JPanel createGradingPanel() {
        JPanel panel;
        
      
            panel = new JPanel();
            tabbedPane.addTab("Grade", null, panel, null);
        

        panel.setLayout(null);

        JLabel lblEnterStudentId = new JLabel("Enter Student ID:");
        lblEnterStudentId.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblEnterStudentId.setBounds(10, 21, 150, 21);
        panel.add(lblEnterStudentId);

        JTextField studentIdField = new JTextField();
        studentIdField.setBounds(170, 21, 100, 21);
        panel.add(studentIdField);

        JButton btnSearchStudent = new JButton("Search Student");
        btnSearchStudent.setBounds(280, 21, 150, 21);
        btnSearchStudent.addActionListener(e -> searchStudent(studentIdField.getText()));
        panel.add(btnSearchStudent);

        JLabel lblStudentName = new JLabel("Student Name:");
        lblStudentName.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblStudentName.setBounds(10, 60, 150, 21);
        panel.add(lblStudentName);

        // Set the name for the studentNameLabel
        JLabel studentNameLabel = new JLabel("");
        studentNameLabel.setName("studentNameLabel");
        studentNameLabel.setBounds(170, 60, 250, 21);
        panel.add(studentNameLabel);

        JLabel lblCourse = new JLabel("Course:");
        lblCourse.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblCourse.setBounds(10, 100, 150, 21);
        panel.add(lblCourse);

        // Set the name for the courseLabel
        JLabel courseLabel = new JLabel("");
        courseLabel.setName("courseLabel");
        courseLabel.setBounds(170, 100, 350, 21);
        panel.add(courseLabel);

        JLabel lblEnterMarks = new JLabel("Enter Marks:");
        lblEnterMarks.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblEnterMarks.setBounds(10, 140, 150, 21);
        panel.add(lblEnterMarks);

        JTextField marksField = new JTextField();
        marksField.setBounds(170, 140, 100, 21);
        panel.add(marksField);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(10, 180, 100, 21);
        btnSubmit.addActionListener(e -> submitGrades(studentIdField.getText(), marksField.getText()));
        panel.add(btnSubmit);

        return panel;
    }


    private void searchStudent(String studentId) {
        if (studentId.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter a student ID.");
            return;  // Exit the method if the studentId is empty
        }

        try {
            int studentIdInt = Integer.parseInt(studentId);

            String url = "jdbc:mysql://localhost:3306/cms_database";
            String user = "root";
            String pass = "";

            try (Connection connection = DriverManager.getConnection(url, user, pass)) {
                String query = "SELECT student_name, course, module, Grade FROM students WHERE student_id = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                    preparedStatement.setInt(1, studentIdInt);
                    try (ResultSet resultSet = preparedStatement.executeQuery()) {
                        if (resultSet.next()) {
                            String studentName = resultSet.getString("student_name");
                            String course = resultSet.getString("course");
                            String module = resultSet.getString("module");
                            String grade = resultSet.getString("Grade");

                            JLabel studentNameLabel = (JLabel) findComponentByName("studentNameLabel");
                            studentNameLabel.setText(studentName);

                            JLabel courseLabel = (JLabel) findComponentByName("courseLabel");
                            courseLabel.setText("Course: " + course + " | Module: " + module + " | Grade: " + grade);
                        } else {
                            JOptionPane.showMessageDialog(frame, "Student not found!");
                        }
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error searching for student in the database.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid student ID.");
        }
    }



    private Component findComponentByName(String name) {
        Component selectedComponent = tabbedPane.getSelectedComponent();
        if (selectedComponent != null) {
            for (Component component : ((Container) selectedComponent).getComponents()) {
                if (name.equals(component.getName())) {
                    return component;
                }
            }
        }
        return null;
    }

    

    private void submitGrades(String studentId, String marks) {
        if (studentId.isEmpty() || marks.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter both student ID and marks.");
            return;
        }

        try {
            int studentIdInt = Integer.parseInt(studentId);
            int marksInt = Integer.parseInt(marks);

            String url = "jdbc:mysql://localhost:3306/cms_database";
            String user = "root";
            String pass = "";

            try (Connection connection = DriverManager.getConnection(url, user, pass)) {
                String query = "UPDATE students SET Grade = ? WHERE student_id = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                    preparedStatement.setInt(1, marksInt);
                    preparedStatement.setInt(2, studentIdInt);

                    int rowsAffected = preparedStatement.executeUpdate();

                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(frame, "Grades submitted successfully.");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to submit grades. Student not found.");
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error submitting grades to the database.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter valid numeric values for student ID and marks.");
        }
    }
}
