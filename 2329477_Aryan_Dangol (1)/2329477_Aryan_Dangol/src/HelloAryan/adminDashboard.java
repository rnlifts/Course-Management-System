
package HelloAryan;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class adminDashboard {
    
	private JTabbedPane tabbedPane;
    private JFrame frame;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                adminDashboard window = new adminDashboard();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * @wbp.parser.entryPoint
     */
    public adminDashboard() {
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
        tabbedPane.addTab("Progress", null, createProgressPanel(), null);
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

        JButton progress = new JButton("Progress");
        progress.setFont(new Font("Tahoma", Font.BOLD, 15));
        progress.addActionListener(e -> openProgressPanel());
        progress.setBounds(48, 570, 137, 44);
        panel.add(progress);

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

    private void openProgressPanel() {
        tabbedPane.setSelectedIndex(4);
    }

 // ...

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

        JButton btnFetchStudentCourses = new JButton("Fetch Student ");
        btnFetchStudentCourses.setBounds(0, 293, 612, 21);
        btnFetchStudentCourses.addActionListener(e -> showStudentCoursesFromDatabase(studentCoursesTableModel));
        panel.add(btnFetchStudentCourses);

        JButton delete = new JButton("Delete");
        delete.setBounds(192, 0, 85, 21);
        panel.add(delete);

        // Add action listener for the delete button
        delete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                int studentId = (int) table.getValueAt(selectedRow, 0);
                deleteStudent(studentId);
                showStudentCoursesFromDatabase(studentCoursesTableModel); // Fetch updated data after deletion
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a student to delete.");
            }
        });

        return panel;
    }

    private void deleteStudent(int studentId) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "DELETE FROM users WHERE std_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, studentId);

                int rowsAffected = preparedStatement.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(frame, "Student deleted successfully.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to delete student. Student not found.");
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error deleting student from the database.");
        }
    }
    // ...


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

        JButton add = new JButton("Add");
        add.setBounds(249, 0, 85, 21);
        add.addActionListener(e -> openAddCourseWindow());
        panel.add(add);

        JButton delete = new JButton("Delete");
        delete.setBounds(118, 0, 85, 21);
        panel.add(delete);

        // Add action listener for the delete button
        delete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                int instructorId = (int) table.getValueAt(selectedRow, 0);
                deleteTutor(instructorId);
                showTutorsFromDatabase(tutorsTableModel); // Fetch updated data after deletion
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a tutor to delete.");
            }
        });

        return panel; // Add this line to return the panel
    }

    
    
    
    private void deleteTutor(int instructorId) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "DELETE FROM instructors WHERE instructor_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, instructorId);

                int rowsAffected = preparedStatement.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(frame, "Tutor deleted successfully.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to delete tutor. Tutor not found.");
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error deleting tutor from the database.");
        }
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

        JButton add = new JButton("Add");
        add.setBounds(324, 0, 85, 21);
        add.addActionListener(e -> openAddCourseWindow()); // Add action to open the addCourse window
        panel.add(add);

        JButton delete = new JButton("Delete");
        delete.setBounds(215, 0, 85, 21);
        panel.add(delete);

        // Add action listener for the delete button
        delete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                int courseId = (int) table.getValueAt(selectedRow, 0);
                deleteCourse(courseId);
                showCoursesFromDatabase(coursesTableModel); // Fetch updated data after deletion
            } else {
                JOptionPane.showMessageDialog(frame, "Please select a course to delete.");
            }
        });

        return panel;
    }

    private void deleteCourse(int courseId) {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try (Connection connection = DriverManager.getConnection(url, user, pass)) {
            String query = "DELETE FROM courses WHERE course_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, courseId);

                int rowsAffected = preparedStatement.executeUpdate();

                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(frame, "Course deleted successfully.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to delete course. Course not found.");
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error deleting course from the database.");
        }
    }


    // Add this method to open the addCourse window
    private void openAddCourseWindow() {
        addCourse addCourseWindow = new addCourse();
        addCourseWindow.frame.setVisible(true);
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
        JPanel panel = new JPanel();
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
        courseLabel.setBounds(170, 100, 250, 21);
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

    private JPanel createProgressPanel() {
        JPanel panel = new JPanel();
        tabbedPane.addTab("Progress", null, panel, null);

        panel.setLayout(null);

        JLabel lblEnterStudentIdProgress = new JLabel("Enter Student ID:");
        lblEnterStudentIdProgress.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblEnterStudentIdProgress.setBounds(10, 21, 150, 21);
        panel.add(lblEnterStudentIdProgress);

        JTextField studentIdFieldProgress = new JTextField();
        studentIdFieldProgress.setBounds(170, 21, 100, 21);
        panel.add(studentIdFieldProgress);

        JButton btnSearchStudentProgress = new JButton("Search Student");
        btnSearchStudentProgress.setBounds(280, 21, 150, 21);
        btnSearchStudentProgress.addActionListener(e -> searchStudentProgress(studentIdFieldProgress.getText()));
        panel.add(btnSearchStudentProgress);

        JLabel lblStudentNameProgress = new JLabel("Student Name:");
        lblStudentNameProgress.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblStudentNameProgress.setBounds(10, 60, 150, 21);
        panel.add(lblStudentNameProgress);

        // Set the name for the studentNameLabelProgress
        JLabel studentNameLabelProgress = new JLabel("");
        studentNameLabelProgress.setName("studentNameLabelProgress");
        studentNameLabelProgress.setBounds(170, 60, 250, 21);
        panel.add(studentNameLabelProgress);

        JLabel lblCourseProgress = new JLabel("Course:");
        lblCourseProgress.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblCourseProgress.setBounds(10, 100, 150, 21);
        panel.add(lblCourseProgress);

        // Set the name for the courseLabelProgress
        JLabel courseLabelProgress = new JLabel("");
        courseLabelProgress.setName("courseLabelProgress");
        courseLabelProgress.setBounds(170, 100, 250, 21);
        panel.add(courseLabelProgress);

        JLabel lblProgress = new JLabel("Progress:");
        lblProgress.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblProgress.setBounds(10, 140, 150, 21);
        panel.add(lblProgress);

        // Set the name for the progressLabel
        JLabel progressLabel = new JLabel("");
        progressLabel.setName("progressLabel");
        progressLabel.setBounds(170, 140, 250, 21);
        panel.add(progressLabel);
        
     // Set the name for the studentNameLabel
        JLabel studentNameLabel = new JLabel("");
        studentNameLabel.setName("studentNameLabel"); // Make sure this line is present
        studentNameLabel.setBounds(170, 60, 250, 21);
        panel.add(studentNameLabel);
        
     // Set the name for the courseLabel
        JLabel courseLabel = new JLabel("");
        courseLabel.setName("courseLabel"); // Make sure this line is present
        courseLabel.setBounds(170, 100, 250, 21);
        panel.add(courseLabel);
        
        JButton upload = new JButton("Upload Level");
        upload.setName("uploadButton"); // Add this line to set the name
        upload.setFont(new Font("Tahoma", Font.BOLD, 12));
        upload.setBounds(10, 200, 110, 21);
        panel.add(upload);

        
    


        return panel;
    }
    @SuppressWarnings("unused")
	private void searchStudentProgress(String studentId) {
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
                            Integer grade = resultSet.getInt("Grade");

                            // Update the labels or components as needed
                            JLabel studentNameLabel = (JLabel) findComponentByName("studentNameLabelProgress");
                            studentNameLabel.setText(studentName);

                            JLabel courseLabel = (JLabel) findComponentByName("courseLabelProgress");
                            courseLabel.setText("Course: " + course + " | Module: " + module);

                            JLabel progressLabel = (JLabel) findComponentByName("progressLabel");

                            // Set progress label based on the grade
                            if (grade == 0) {
                                progressLabel.setText("Marks yet to be added");
                                JButton uploadButton = (JButton) findComponentByName("uploadButton");
                                uploadButton.setEnabled(false);
                            

                            
                            }else if (grade >= 40) {
                                    progressLabel.setText("Progress: Pass");

                                    // Enable the upload button
                                    JButton uploadButton = (JButton) findComponentByName("uploadButton");
                                    uploadButton.setEnabled(true);

                                    uploadButton.addActionListener(e -> {
                                        // Open the UploadLevel page and pass the student ID
                                        openUploadLevel(studentId);
                                    });

                                } else if(grade < 40) {
                                	
                                	
                                    progressLabel.setText("Progress: Fail");

                                    // Disable the upload button
                                    JButton uploadButton = (JButton) findComponentByName("uploadButton");
                                    uploadButton.setEnabled(false);

                                    // Display a message
                                    JOptionPane.showMessageDialog(frame, "Student has failed and cannot upload.");
                                }
                            
                            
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


    private void openUploadLevel(String studentId) {
        // Implement the logic to open the UploadLevel page and pass the student ID
        // For example, you can create a new instance of the UploadLevel class and pass the student ID
        Uploadlevel Uploadlevel = new Uploadlevel(studentId);
        Uploadlevel.frame.setVisible(true); // Make the frame visible
    }

}
