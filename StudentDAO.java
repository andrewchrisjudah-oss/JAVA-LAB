package dao;

import util.DBUtil;
import model.Student;
import java.sql.*;

public class StudentDAO {

    public void insertStudent(Student s) throws Exception {

        Connection con = DBUtil.getConnection();
        String query = "INSERT INTO students VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getName());
        ps.setString(3, s.getDepartment());
        ps.setDouble(4, s.getPercentage());

        ps.executeUpdate();
        con.close();
    }

    public void fetchStudents() throws Exception {

        Connection con = DBUtil.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            System.out.println(
                rs.getInt(1) + " " +
                rs.getString(2) + " " +
                rs.getString(3) + " " +
                rs.getDouble(4)
            );
        }
        con.close();
    }
}
