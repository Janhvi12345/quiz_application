package controller;

import java.util.List;

import model.dao.AdminDao;
import model.entity.Admin;
import model.entity.Question;

public class AdminController {

	AdminDao dao;
	
	public AdminController() {
		dao = new AdminDao();
	}
	
	public boolean validateAdmin(Admin admin) {
		return dao.validateAdmin(admin);
	}
	
	public boolean addQuestion(Question question) {
		return dao.addQuestion(question);
		
	}
	
	public Question viewEmployee(int id) {
		return dao.viewQuestion(id);
	}
	
	public List<Question> viewAllQuestion(){
		return dao.viewAllQuestion();
	}
	
	public boolean deleteQuestion(int id) {
		return dao.deleteQuestion(id);
	}
	
	public boolean deleteAllQuestion() {
		return dao.deleteAllQuestion();
	}
}
