import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class StudentGUI extends JFrame implements ActionListener {

    // Labels
    private StudentDAO dao = new StudentDAO();
    private JLabel lblId, lblFirstName, lblLastName, lblMajor, lblPhone, lblGPA, lblDOB;

    // Text Fields
    private JTextField txtId, txtFirstName, txtLastName,
            txtMajor, txtPhone, txtGPA, txtDOB;

    // Buttons
    private JButton btnAdd;
    private JButton btnShow;
    private JButton btnSearch;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    // Table
    private JTable table;
    private JScrollPane scrollPane;
    private DefaultTableModel model;

    public StudentGUI() {

        // Window
        setTitle("Student Management System");
        setSize(850, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Labels
        lblId = new JLabel("Student ID");
        lblFirstName = new JLabel("First Name");
        lblLastName = new JLabel("Last Name");
        lblMajor = new JLabel("Major");
        lblPhone = new JLabel("Phone");
        lblGPA = new JLabel("GPA");
        lblDOB = new JLabel("Date of Birth (yyyy-mm-dd)");

        // Text Fields
        txtId = new JTextField();
        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtMajor = new JTextField();
        txtPhone = new JTextField();
        txtGPA = new JTextField();
        txtDOB = new JTextField();

        // Button
        btnAdd = new JButton("Add Student");
        btnShow = new JButton("Show Students");
        btnSearch = new JButton("Search");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        // Button Listener
        btnAdd.addActionListener(this);
        btnShow.addActionListener(this);
        btnSearch.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        btnClear.addActionListener(this);

        String[] columns = {
                "ID",
                "First Name",
                "Last Name",
                "Major",
                "Phone",
                "GPA",
                "DOB"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        scrollPane = new JScrollPane(table);

        // Position Components
        lblId.setBounds(50, 30, 150, 25);
        txtId.setBounds(220, 30, 200, 25);

        lblFirstName.setBounds(50, 70, 150, 25);
        txtFirstName.setBounds(220, 70, 200, 25);

        lblLastName.setBounds(50, 110, 150, 25);
        txtLastName.setBounds(220, 110, 200, 25);

        lblMajor.setBounds(50, 150, 150, 25);
        txtMajor.setBounds(220, 150, 200, 25);

        lblPhone.setBounds(50, 190, 150, 25);
        txtPhone.setBounds(220, 190, 200, 25);

        lblGPA.setBounds(50, 230, 150, 25);
        txtGPA.setBounds(220, 230, 200, 25);

        lblDOB.setBounds(50, 270, 170, 25);
        txtDOB.setBounds(220, 270, 200, 25);

       btnSearch.setBounds(130,330,120,35);
btnAdd.setBounds(280,330,120,35);
btnUpdate.setBounds(430,330,120,35);

btnDelete.setBounds(130,380,120,35);
btnClear.setBounds(280,380,120,35);
btnShow.setBounds(430,380,120,35);

       scrollPane.setBounds(30,440,620,150);

        // Add Components
        add(lblId);
        add(txtId);

        add(lblFirstName);
        add(txtFirstName);

        add(lblLastName);
        add(txtLastName);

        add(lblMajor);
        add(txtMajor);

        add(lblPhone);
        add(txtPhone);

        add(lblGPA);
        add(txtGPA);

        add(lblDOB);
        add(txtDOB);

        add(btnAdd);
        add(btnShow);
        add(btnSearch);
        add(btnUpdate);
        add(btnDelete);
        add(btnClear);

        add(scrollPane);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnAdd) {
            addStudent();
        } else if (e.getSource() == btnShow) {
            showStudents();
        } else if (e.getSource() == btnSearch) {

            searchStudent();

        } else if (e.getSource() == btnUpdate) {

            updateStudent();

        }

        else if (e.getSource() == btnDelete) {

            deleteStudent();

        }else if (e.getSource() == btnClear) {

    clearFields();

}
    }

    private void addStudent() {

        try {

            Student student = new Student(
                    txtId.getText(),
                    txtFirstName.getText(),
                    txtLastName.getText(),
                    txtMajor.getText(),
                    txtPhone.getText(),
                    Double.parseDouble(txtGPA.getText()),
                    txtDOB.getText());

            if (dao.addStudent(student)) {

                JOptionPane.showMessageDialog(this,
                        "Student Added Successfully!");

                clearFields();

                showStudents(); // Refresh the table automatically

            } else {

                JOptionPane.showMessageDialog(this,
                        "Failed to Add Student!");

            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input!");

            ex.printStackTrace();
        }

    }

    private void showStudents() {

        model.setRowCount(0);

        ArrayList<Student> students = dao.getAllStudents();

        for (Student s : students) {

            Object[] row = {

                    s.getStudentId(),
                    s.getFirstName(),
                    s.getLastName(),
                    s.getMajor(),
                    s.getPhone(),
                    s.getGpa(),
                    s.getDob()

            };

            model.addRow(row);

        }

    }

    private void searchStudent() {

        Student student = dao.searchStudent(txtId.getText());

        if (student != null) {

            txtFirstName.setText(student.getFirstName());

            txtLastName.setText(student.getLastName());

            txtMajor.setText(student.getMajor());

            txtPhone.setText(student.getPhone());

            txtGPA.setText(String.valueOf(student.getGpa()));

            txtDOB.setText(student.getDob());

        }

        else {

            JOptionPane.showMessageDialog(this,
                    "Student Not Found");

        }

    }

    private void updateStudent() {

        try {

            Student student = new Student(

                    txtId.getText(),
                    txtFirstName.getText(),
                    txtLastName.getText(),
                    txtMajor.getText(),
                    txtPhone.getText(),
                    Double.parseDouble(txtGPA.getText()),
                    txtDOB.getText()

            );

            if (dao.updateStudent(student)) {

                JOptionPane.showMessageDialog(this,
                        "Student Updated Successfully!");

                showStudents();

                clearFields();

            }

            else {

                JOptionPane.showMessageDialog(this,
                        "Update Failed!");

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

    private void deleteStudent() {

        int choice = JOptionPane.showConfirmDialog(

                this,

                "Delete this student?",

                "Confirm",

                JOptionPane.YES_NO_OPTION

        );

        if (choice == JOptionPane.YES_OPTION) {

            if (dao.deleteStudent(txtId.getText())) {

                JOptionPane.showMessageDialog(this,
                        "Student Deleted Successfully!");

                clearFields();

                showStudents();

            }

            else {

                JOptionPane.showMessageDialog(this,
                        "Delete Failed!");

            }

        }

    }

    private void clearFields() {

    txtId.setText("");
    txtFirstName.setText("");
    txtLastName.setText("");
    txtMajor.setText("");
    txtPhone.setText("");
    txtGPA.setText("");
    txtDOB.setText("");

    table.clearSelection();

    txtId.requestFocus();

}
}