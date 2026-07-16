public class Student {

    private String studentId;
    private String firstName;
    private String lastName;
    private String major;
    private String phone;
    private double gpa;
    private String dob;

    public Student(String studentId, String firstName, String lastName,
            String major, String phone, double gpa, String dob) {

        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.major = major;
        this.phone = phone;
        this.gpa = gpa;
        this.dob = dob;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getMajor() {
        return major;
    }

    public String getPhone() {
        return phone;
    }

    public double getGpa() {
        return gpa;
    }

    public String getDob() {
        return dob;
    }
}
