package controller;

import java.util.List;

import model.dao.QuestionDao;
import model.dao.ResultDao;
import model.dao.StudentDao;
import model.entity.Question;
import model.entity.Result;
import model.entity.Student;
import model.utility.ScoreUtility;

public class StudentController {

	StudentDao dao;
	QuestionDao qdao;
	ResultDao rDao;
	
	public StudentController() {
		dao = new StudentDao();
		qdao = new QuestionDao();
		rDao = new ResultDao();
	}
	
	
	public boolean validateStudent(Student student) {
		return dao.validateStudent(student);
	}
	
	public Student getStudentbyEmail(String email) {
		return dao.getStudentbyEmail(email);
	}
	
	public List<Question> getAllQuestion(){
	 return qdao.getAllQuestion();
	}
	
	public int calculateScore(List<Question> questions, List<String> answers) {
		return ScoreUtility.calculateScore(questions, answers);
	}
	
	public boolean addResult(Result result) {
		return rDao.addResult(result);
	}
}
