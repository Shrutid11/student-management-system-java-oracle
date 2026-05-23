import java.sql.*;

public class StudentDAO {

    Connection con = DBConnection.getConnection();

    // Add Student
    public void addStudent(Student student) {

        String query =
                "INSERT INTO students(name, age, course, marks) VALUES(?, ?, ?, ?)";

        try {

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, student.getName());
            pst.setInt(2, student.getAge());
            pst.setString(3, student.getCourse());
            pst.setDouble(4, student.getMarks());

            pst.executeUpdate();

            System.out.println("\nStudent Added Successfully");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // View Students
    public void viewStudents() {

        String query = "SELECT * FROM students";

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\nID\tNAME\tAGE\tCOURSE\tMARKS\tGRADE");

            while (rs.next()) {

                double marks = rs.getDouble("marks");

                String grade = calculateGrade(marks);

                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getInt("age") + "\t" +
                        rs.getString("course") + "\t" +
                        marks + "\t" +
                        grade
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Search Student
    public void searchStudent(int id) {

        String query =
                "SELECT * FROM students WHERE id=?";

        try {

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println("\nStudent Found:");

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("course") + " | " +
                        rs.getDouble("marks")
                );

            } else {

                System.out.println("\nStudent Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Update Marks
    public void updateMarks(int id, double marks) {

        String query =
                "UPDATE students SET marks=? WHERE id=?";

        try {

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setDouble(1, marks);

            pst.setInt(2, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {

                System.out.println("\nMarks Updated Successfully");

            } else {

                System.out.println("\nStudent Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        String query =
                "DELETE FROM students WHERE id=?";

        try {

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {

                System.out.println("\nStudent Deleted Successfully");

            } else {

                System.out.println("\nStudent Not Found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Grade Logic
    private String calculateGrade(double marks) {

        if (marks >= 90)
            return "A+";

        else if (marks >= 75)
            return "A";

        else if (marks >= 60)
            return "B";

        else if (marks >= 40)
            return "C";

        else
            return "Fail";
    }
}