package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.entity.Admin;
import model.entity.Question;
import model.utility.ConnectionUtil;

public class AdminDao {
	Connection con;
	PreparedStatement ps;
	ResultSet rs;

	public AdminDao() {
		con = ConnectionUtil.getConnection();
	}

	public boolean validateAdmin(Admin admin) {
		String query = "select * from admin where a_id = ? and password = ?";
		try {
			ps = con.prepareStatement(query);
			ps.setInt(1, admin.getaId());
			ps.setString(2, admin.getPassword());

			rs = ps.executeQuery();

			if (rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	public boolean addQuestion(Question question) {
		String query = "insert into question(question, option_a, option_b, option_c, option_d, answer) values(?,?,?,?,?,?)";
		try {
			ps = con.prepareStatement(query);
			ps.setString(1, question.getQuestion());
			ps.setString(2, question.getOptionA());
			ps.setString(3, question.getOptionB());
			ps.setString(4, question.getOptionC());
			ps.setString(5, question.getOptionD());
			ps.setString(6, question.getAnswer());

			if (ps.executeUpdate() > 0) {
				return true;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	public boolean deleteQuestion(int id) {
		String query = "delete from question where q_id=?";
		try {
			ps = con.prepareStatement(query);
			if (ps.executeUpdate() > 0) {
				return true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;

	}

	public boolean deleteAllQuestion() {
		String query = "delete * from question";
		try {
			ps = con.prepareStatement(query);

			if (ps.executeUpdate() > 0) {
				return true;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;
	}

	public Question viewQuestion(int id) {
		String query = "select * from question where q_id = ?";

		try {
			ps = con.prepareStatement(query);
			ps.setInt(1, id);
			rs = ps.executeQuery();

			if (rs.next()) {
				return new Question(rs.getInt("q_id"), rs.getString("question"), rs.getString("option_a"),
						rs.getString("option_b"), rs.getString("option_c"), rs.getString("option_d"),
						rs.getString("answer"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;

	}

	public List<Question> viewAllQuestion() {
		List<Question> data = new ArrayList<Question>();
		String query = "select * from question";
		try {
			ps = con.prepareStatement(query);
			rs = ps.executeQuery();

			if (rs.next()) {
				do {
					data.add(new Question(rs.getInt("q_id"), rs.getString("question"), rs.getString("option_a"),
							rs.getString("option_b"), rs.getString("option_c"), rs.getString("option_d"),
							rs.getString("answer")));
				} while (rs.next());

				return data;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;

	}

	public int addMultipleQuestion(List<Question> quesList) {
		String query = "insert into question(question, option_a, option_b, option_c, option_d, answer) values(?,?,?,?,?,?)";
		int resultCount = 0;

		try {
			ps = con.prepareStatement(query);
			for (Question ques : quesList) {
				ps.setString(1, ques.getQuestion());
				ps.setString(2, ques.getOptionA());
				ps.setString(3, ques.getOptionB());
				ps.setString(4, ques.getOptionD());
				ps.setString(5, ques.getAnswer());
				ps.addBatch();
			}
			int[] result = ps.executeBatch();
			for (int r : result) {
				if (r > 0) {
					resultCount++;
				}
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return resultCount;

	}
}
