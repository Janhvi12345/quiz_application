package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.entity.Result;
import model.utility.ConnectionUtil;

public class ResultDao {
 
	Connection con;
	PreparedStatement ps;
	
	public ResultDao() {
		con = ConnectionUtil.getConnection();
	}
	
	public boolean addResult(Result result) {
		String query = "insert into result(score, result, s_id) value (?,?,?)";
		
		try {
			ps = con.prepareStatement(query);
			ps.setInt(1, result.getScore());
			ps.setString(2, result.getResult());
			ps.setInt(3, result.getsId());
			
			if(ps.executeUpdate()>0) {
				return true;
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
}
