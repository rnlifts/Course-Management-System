package HelloAryan;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class student {
    private JTabbedPane tabbedPane;
    private JFrame frame;
    private JLabel name;
    private JButton newmodule;
    
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                student window = new student("LoggedInUsername", 0);
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * @wbp.parser.entryPoint
     */
    public student(String loggedInUsername, int studentId) {
        initialize(loggedInUsername, studentId);
    }

    private void initialize(String loggedInUsername, int studentId) {
        frame = new JFrame();
        frame.getContentPane().setBackground(new Color(240, 240, 240));
        frame.setBounds(100, 100, 977, 777);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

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
        Courses.addActionListener(e -> openCoursesDashboard());
        Courses.setBounds(48, 235, 137, 50);
        panel.add(Courses);

        JButton Tutors = new JButton("Tutors");
        Tutors.setFont(new Font("Tahoma", Font.BOLD, 15));
        Tutors.addActionListener(e -> openTutorsDashboard());
        Tutors.setBounds(48, 313, 137, 50);
        panel.add(Tutors);

        JButton btnNewButton = new JButton("Students");
        btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnNewButton.addActionListener(e -> openStudentsDashboard());
        btnNewButton.setBounds(48, 397, 137, 50);
        panel.add(btnNewButton);

        newmodule = new JButton("Enroll in new module");
        newmodule.setFont(new Font("Tahoma", Font.BOLD, 10));
        newmodule.setBounds(45, 485, 140, 44);
        panel.add(newmodule);

        // Action listener for the newmodule button
        newmodule.addActionListener(e -> {
            // Check if the student's level is greater than 1 and enable/disable the button accordingly
            if (isStudentLevelGreaterThanOne(loggedInUsername, studentId)) {
                enrollInNewModule(studentId);
            } else {
                JOptionPane.showMessageDialog(frame, "You are not upgraded. Upgrade to Level 2 or higher to enroll in a new module.");
            }
        });


        


        
       
        JLabel studentLabel = new JLabel("Student Dashboard");
        studentLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        studentLabel.setForeground(new Color(0, 0, 0));
        studentLabel.setBounds(32, 151, 172, 13);
        panel.add(studentLabel);

        name = new JLabel("");
        name.setBackground(new Color(255, 255, 0));
        name.setBounds(88, 187, 116, 13);
        panel.add(name);
        name.setText(loggedInUsername);

        JLabel id = new JLabel("");
        id.setBounds(88, 210, 116, 13);
        panel.add(id);
        id.setText("ID: " + studentId);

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

        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(297, 305, 617, 341);
        frame.getContentPane().add(tabbedPane);

        JPanel panel_4 = createTabOnePanel(loggedInUsername, studentId);
        tabbedPane.addTab("Students", null, panel_4, null);

        JPanel panel_7 = createTutorsPanel();
        tabbedPane.addTab("Tutors", null, panel_7, null);

        JPanel panel_6 = createCoursesPanel(loggedInUsername, studentId);
        tabbedPane.addTab("Courses", null, panel_6, null);

        frame.setVisible(true);
    }
    
    private void enrollInNewModule(int studentId) {
		new NewModuleEnroll(studentId);
		
	}

	private boolean isStudentLevelGreaterThanOne(String loggedInUsername, int studentId) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "SELECT level FROM users WHERE username = ? AND std_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, loggedInUsername);
                preparedStatement.setInt(2, studentId);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        int studentLevel = resultSet.getInt("level");
                        return studentLevel > 1;
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error fetching student level data from the database.");
        }
        return false;
    }

    private void openCoursesDashboard() {
        tabbedPane.setSelectedIndex(2);
    }

    private void openTutorsDashboard() {
        tabbedPane.setSelectedIndex(1);
    }

    private void openStudentsDashboard() {
        tabbedPane.setSelectedIndex(0);
    }

    private JPanel createTabOnePanel(String loggedInUsername, int studentId) {
        JPanel panel = new JPanel();

        DefaultTableModel studentCoursesTableModel = new DefaultTableModel();
        studentCoursesTableModel.addColumn("Student ID");
        studentCoursesTableModel.addColumn("Student Name");
        studentCoursesTableModel.addColumn("Course");
        studentCoursesTableModel.addColumn("Level");

        panel.setLayout(null);

        JTable table = new JTable(studentCoursesTableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 21, 612, 272);
        panel.add(scrollPane);

        JButton btnFetchStudentCourses = new JButton("Fetch Student Courses");
        btnFetchStudentCourses.setBounds(0, 293, 612, 21);
        btnFetchStudentCourses.addActionListener(e -> showStudentCoursesFromDatabase(studentCoursesTableModel, loggedInUsername, studentId));
        panel.add(btnFetchStudentCourses);

        return panel;
    }

    private void showStudentCoursesFromDatabase(DefaultTableModel model, String loggedInUsername, int studentId) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "SELECT std_id, username, courses, level FROM users WHERE username = ? AND std_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, loggedInUsername);
                preparedStatement.setInt(2, studentId);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    model.setRowCount(0);

                    while (resultSet.next()) {
                        int fetchedStudentId = resultSet.getInt("std_id");
                        String studentName = resultSet.getString("username");
                        String course = resultSet.getString("courses");
                        int module = resultSet.getInt("level");
                        model.addRow(new Object[]{fetchedStudentId, studentName, course, module});
                    }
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

    private JPanel createCoursesPanel(String loggedInUsername, int studentId) {
        JPanel panel = new JPanel();

        DefaultTableModel coursesTableModel = new DefaultTableModel();
        coursesTableModel.addColumn("Student ID");
        coursesTableModel.addColumn("Student Name");
        coursesTableModel.addColumn("Course Name");
        coursesTableModel.addColumn("Module Name");
        panel.setLayout(null);

        JTable table = new JTable(coursesTableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 21, 612, 272);
        panel.add(scrollPane);

        JButton btnFetchCourses = new JButton("Fetch Courses");
        btnFetchCourses.setBounds(0, 293, 612, 21);
        btnFetchCourses.addActionListener(e -> showStudentCoursesFromDatabase1(coursesTableModel, loggedInUsername, studentId));
        panel.add(btnFetchCourses);

        return panel;
    }

    private void showStudentCoursesFromDatabase1(DefaultTableModel model, String loggedInUsername, int studentId) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            // Fetch the details of the logged-in student based on username and student_id
            String query = "SELECT student_id, student_name, course, module FROM students WHERE student_name = ? AND student_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, loggedInUsername);
                preparedStatement.setInt(2, studentId);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    model.setRowCount(0);

                    while (resultSet.next()) {
                        int fetchedStudentId = resultSet.getInt("student_id");
                        String studentName = resultSet.getString("student_name");
                        String course = resultSet.getString("course");
                        String module = resultSet.getString("module");

                        model.addRow(new Object[]{fetchedStudentId, studentName, course, module});
                    }
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error fetching student course data from the database.");
        }
    }
}
