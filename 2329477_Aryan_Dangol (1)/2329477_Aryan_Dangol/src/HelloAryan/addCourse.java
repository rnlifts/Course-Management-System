package HelloAryan;

import java.awt.Font;
import javax.swing.JOptionPane;


import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class addCourse {

    JFrame frame;
    private JTextField course;
    private JTextField courseName;
    private JTextField levelname;

    private Connection connection;
    private JTextField tutorName;
    private JTextField tutorId;
    private JTextField tutorSubject;
    private JTextField typeField;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    addCourse window = new addCourse();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public addCourse() {
        initialize();
        connectToDatabase();
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 661, 593);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblNewLabel = new JLabel("course_id");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblNewLabel.setBounds(62, 83, 100, 13);
        frame.getContentPane().add(lblNewLabel);

        JLabel name = new JLabel("course_name");
        name.setFont(new Font("Tahoma", Font.BOLD, 15));
        name.setBounds(62, 121, 128, 13);
        frame.getContentPane().add(name);

        JLabel level = new JLabel("Level");
        level.setFont(new Font("Tahoma", Font.BOLD, 15));
        level.setBounds(62, 167, 76, 13);
        frame.getContentPane().add(level);

        JLabel it = new JLabel("Courses");
        it.setFont(new Font("Tahoma", Font.BOLD, 15));
        it.setBounds(220, 36, 174, 13);
        frame.getContentPane().add(it);

        course = new JTextField();
        course.setBounds(165, 82, 96, 19);
        frame.getContentPane().add(course);
        course.setColumns(10);

        courseName = new JTextField();
        courseName.setBounds(186, 120, 96, 19);
        frame.getContentPane().add(courseName);
        courseName.setColumns(10);

        levelname = new JTextField();
        levelname.setBounds(127, 166, 96, 19);
        frame.getContentPane().add(levelname);
        levelname.setColumns(10);

        JButton add = new JButton("Add");
        add.setBounds(45, 215, 85, 21);
        frame.getContentPane().add(add);
        add.addActionListener(e -> addCourseToDatabase());

        JButton fetch = new JButton("Fetch");
        fetch.setBounds(140, 215, 85, 21);
        frame.getContentPane().add(fetch);
        fetch.addActionListener(e -> fetchCourseDetails());

        JButton edit = new JButton("Update");
        edit.setBounds(235, 215, 85, 21);
        frame.getContentPane().add(edit);
        
        JLabel lblNewLabel_1 = new JLabel("Tutors");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 17));
        lblNewLabel_1.setBounds(164, 288, 138, 13);
        frame.getContentPane().add(lblNewLabel_1);
        
        JLabel lblNewLabel_2 = new JLabel("Name");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNewLabel_2.setBounds(72, 398, 66, 13);
        frame.getContentPane().add(lblNewLabel_2);
        
        JLabel lblNewLabel_3 = new JLabel("teacher_id");
        lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNewLabel_3.setBounds(62, 356, 77, 13);
        frame.getContentPane().add(lblNewLabel_3);
        
        JLabel subject = new JLabel("Subject");
        subject.setFont(new Font("Tahoma", Font.BOLD, 13));
        subject.setBounds(85, 443, 77, 13);
        frame.getContentPane().add(subject);
        
        tutorName = new JTextField();
        tutorName.setBounds(165, 396, 96, 19);
        frame.getContentPane().add(tutorName);
        tutorName.setColumns(10);
        
        tutorId = new JTextField();
        tutorId.setBounds(165, 354, 96, 19);
        frame.getContentPane().add(tutorId);
        tutorId.setColumns(10);
        
        tutorSubject = new JTextField();
        tutorSubject.setBounds(165, 441, 96, 19);
        frame.getContentPane().add(tutorSubject);
        tutorSubject.setColumns(10);
        
        JButton addtutor = new JButton("AddTutor");
        addtutor.setBounds(62, 479, 85, 21);
        frame.getContentPane().add(addtutor);
        addtutor.addActionListener(e -> addTutorToDatabase());
        
        JButton Fetchtutor = new JButton("FetchTutor");
        Fetchtutor.setBounds(165, 479, 85, 21);
        frame.getContentPane().add(Fetchtutor);
        Fetchtutor.addActionListener(e -> fetchTutorDetails());
        
        JButton update_tutor = new JButton("UpdateTutor");
        update_tutor.setFont(new Font("Tahoma", Font.PLAIN, 10));
        update_tutor.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        		updateTutorInDatabase();
        		
        		
        	}
        });
        update_tutor.setBounds(273, 479, 148, 21);
        frame.getContentPane().add(update_tutor);
        
        JLabel type = new JLabel("Type");
        type.setFont(new Font("Tahoma", Font.BOLD, 13));
        type.setBounds(315, 85, 66, 30);
        frame.getContentPane().add(type);
        
        typeField = new JTextField();
        typeField.setBounds(411, 92, 96, 19);
        frame.getContentPane().add(typeField);
        typeField.setColumns(10);
        edit.addActionListener(e -> updateCourseInDatabase());
    }
    
    
    private void updateTutorInDatabase() {
        try {
            String instructorId = tutorId.getText();
            String updatedName = tutorName.getText();
            String updatedSubject = tutorSubject.getText();

            String query = "UPDATE instructors SET instructor_name = ?, subject = ? WHERE instructor_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, updatedName);
                preparedStatement.setString(2, updatedSubject);
                preparedStatement.setString(3, instructorId);
                int rowsAffected = preparedStatement.executeUpdate();
                if (rowsAffected > 0) {
                    displayMessage("Tutor updated successfully!");
                } else {
                    displayMessage("Tutor with ID " + instructorId + " not found. Update failed.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private void connectToDatabase() {
        String url = "jdbc:mysql://localhost:3306/cms_database";
        String user = "root";
        String pass = "";

        try {
            connection = DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    
    
    
    
    private void addTutorToDatabase() {
        try {
            String instructorId = tutorId.getText();
            if (isInstructorIdExists(instructorId)) {
                displayMessage("Tutor with ID " + instructorId + " already exists. Please choose a different ID.");
            } else {
                String query = "INSERT INTO instructors (instructor_id, instructor_name, subject) VALUES (?, ?, ?)";
                try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                    preparedStatement.setString(1, instructorId);
                    preparedStatement.setString(2, tutorName.getText());
                    preparedStatement.setString(3, tutorSubject.getText());
                    preparedStatement.executeUpdate();
                    displayMessage("Tutor added successfully!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    
    
    private boolean isInstructorIdExists(String instructorId) throws SQLException {
        String query = "SELECT COUNT(*) FROM instructors WHERE instructor_id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, instructorId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                resultSet.next();
                return resultSet.getInt(1) > 0;
            }
        }
    }
    
    
    private void fetchTutorDetails() {
        String instructorId = tutorId.getText();
        try {
            String query = "SELECT instructor_name, subject FROM instructors WHERE instructor_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, instructorId);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        tutorName.setText(resultSet.getString("instructor_name"));
                        tutorSubject.setText(resultSet.getString("subject"));
                        displayMessage("Tutor details fetched successfully!");
                    } else {
                        displayMessage("Tutor with ID " + instructorId + " not found.");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    
    

    private void addCourseToDatabase() {
        try {
            String courseId = course.getText();
            if (isCourseIdExists(courseId)) {
                displayMessage("Course with ID " + courseId + " already exists. Please choose a different ID.");
            } else {
                String query = "INSERT INTO courses (course_id, course_name, level, type) VALUES (?, ?, ?, ?)";
                try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                    preparedStatement.setString(1, courseId);
                    preparedStatement.setString(2, courseName.getText());
                    preparedStatement.setString(3, levelname.getText());
                    preparedStatement.setString(4, typeField.getText());
                    preparedStatement.executeUpdate();
                    displayMessage("Course added successfully!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private boolean isCourseIdExists(String courseId) throws SQLException {
        String query = "SELECT COUNT(*) FROM courses WHERE course_id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, courseId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                resultSet.next();
                return resultSet.getInt(1) > 0;
            }
        }
    }

    private void fetchCourseDetails() {
        String courseId = course.getText();
        try {
            String query = "SELECT course_name, level FROM courses WHERE course_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, courseId);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                        courseName.setText(resultSet.getString("course_name"));
                        levelname.setText(resultSet.getString("level"));
                        typeField.setText(resultSet.getString("type"));
                        displayMessage("Course details fetched successfully!");
                    } else {
                        displayMessage("Course with ID " + courseId + " not found.");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateCourseInDatabase() {
        try {
            String courseId = course.getText();
            String updatedName = courseName.getText();
            String updatedLevel = levelname.getText();

            String query = "UPDATE courses SET course_name = ?, level = ? WHERE course_id = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, updatedName);
                preparedStatement.setString(2, updatedLevel);
                preparedStatement.setString(3, courseId);
                int rowsAffected = preparedStatement.executeUpdate();
                if (rowsAffected > 0) {
                    displayMessage("Course updated successfully!");
                } else {
                    displayMessage("Course with ID " + courseId + " not found. Update failed.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void displayMessage(String message) {
        JOptionPane.showMessageDialog(frame, message);
    }

	public JComponent getFrame() {
		// TODO Auto-generated method stub
		return null;
	}
}
