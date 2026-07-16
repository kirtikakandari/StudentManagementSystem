import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class StudentDAO {

    // Add Student
    public boolean addStudent(Student student) {

        String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, student.getStudentId());
            ps.setString(2, student.getFirstName());
            ps.setString(3, student.getLastName());
            ps.setString(4, student.getMajor());
            ps.setString(5, student.getPhone());
            ps.setDouble(6, student.getGpa());
            ps.setString(7, student.getDob());

            int rows = ps.executeUpdate();

            con.close();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Show All Students
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> list = new ArrayList<>();

        String query = "SELECT * FROM students";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Student student = new Student(

                        rs.getString("Student_ID"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("major"),
                        rs.getString("Phone"),
                        rs.getDouble("GPA"),
                        rs.getString("DOB")

                );

                list.add(student);

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }

    public Student searchStudent(String studentId) {

        String query = "SELECT * FROM students WHERE Student_ID = ?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Student student = new Student(

                        rs.getString("Student_ID"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("major"),
                        rs.getString("Phone"),
                        rs.getDouble("GPA"),
                        rs.getString("DOB")

                );

                con.close();

                return student;

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }
    public boolean updateStudent(Student student) {

    String query = "UPDATE students SET first_name=?, last_name=?, major=?, Phone=?, GPA=?, DOB=? WHERE Student_ID=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, student.getFirstName());
        ps.setString(2, student.getLastName());
        ps.setString(3, student.getMajor());
        ps.setString(4, student.getPhone());
        ps.setDouble(5, student.getGpa());
        ps.setString(6, student.getDob());
        ps.setString(7, student.getStudentId());

        int rows = ps.executeUpdate();

        con.close();

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();

    }

    return false;
}
public boolean deleteStudent(String studentId) {

    String query = "DELETE FROM students WHERE Student_ID=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, studentId);

        int rows = ps.executeUpdate();

        con.close();

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();

    }

    return false;
}

}