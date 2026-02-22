package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.entity.Student;
import model.utility.ConnectionUtil;

public class StudentDao {
  
	Connection con ;
	PreparedStatement ps;
	ResultSet rs;
	
	public StudentDao() {
		con = ConnectionUtil.getConnection();
	}
	
	public Student getStudentbyEmail(String email) {
		String query = "select * from student where email = ?";
		
		try {
			ps = con.prepareStatement(query);
			ps.setString(1, email);
			
			rs = ps.executeQuery();
			if(rs.next()) {
				return new Student(rs.getInt("s_id"), rs.getString("name"), rs.getString("password"), rs.getString("email"), rs.getString("gender"), rs.getString("qualification"), rs.getDate("dob"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public boolean validateStudent(Student student) {
		String query = "select * from student where email = ? and password = ?";
		
		try {
			ps = con.prepareStatement(query);
			ps.setString(1, student.getEmail());
			ps.setString(2, student.getPassword());
			rs = ps.executeQuery();
			
			if(rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
		
	}
}
