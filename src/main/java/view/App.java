package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import controller.AdminController;
import controller.StudentController;
import model.entity.Admin;
import model.entity.Question;
import model.entity.Result;
import model.entity.Student;
import model.exception.InsufficientQuestionException;
import model.exception.NoQuestionFoundException;
import model.utility.TrackStudentId;

public class App {

	AdminController controller;
	Scanner sc ;
	StudentController sController;
	
	public App() {
		controller = new AdminController();
		sc = new Scanner(System.in);
		sController = new StudentController();
	}
	
	public boolean studentValidate() {
		System.out.println("Enter the email:");
		String email = sc.nextLine();
		
		System.out.println("Enter the password:");
		String password = sc.nextLine();
		
		Student s = new Student();
		s.setEmail(email);
		s.setPassword(password);
		
		boolean result = sController.validateStudent(s);
		if(result) {
			Student stud = sController.getStudentbyEmail(email);
			int sId = stud.getsId();
			
			// Track the student till the app is running
			TrackStudentId.setStudentId(sId);
		}
		return result;
	}
	
	public int takeTest() {
		//1. fetch the question
		List<Question> questions = sController.getAllQuestion();
		if(questions.size()>=10) {
			//take test
			int qcnt = 1;
			List<String> answers = new ArrayList<String>();
			
			for(Question q : questions) {
				System.out.println("=============================");
				System.out.println(qcnt + ":" + q.getQuestion());
				System.out.println("a :" + q.getOptionA());
				System.out.println("b :"+ q.getOptionB());
				System.out.println("c :"+ q.getOptionC());
				System.out.println("d :"+ q.getOptionD());
				System.out.println("Choose the correct option");
				String answer = sc.nextLine();
				answers.add(answer);
				qcnt++;

			}
			// 3. calculated score
			int score = sController.calculateScore(questions, answers);
			//4 . Store the result in result table
			
			int sId = TrackStudentId.getStudentId();
			String status = (score>6) ? "passed" : "failed";
			Result result = new Result(score, status, sId);
			if(!sController.addResult(result)) {
				throw new RuntimeException("Something went wrong");
			}
			return score;
			
		}
		else {
			
			throw new InsufficientQuestionException("Questions are not sufficient to take the test");
		}
		
	}
	
	public boolean adminValidate() {
		System.out.println("Enter the admin id:");
		Integer id = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter the password:");
		String password = sc.nextLine();
		
		Admin admin = new Admin(id, password);
		return controller.validateAdmin(admin);
		}
	
	public boolean addQuestion() {
		System.out.println("Enter Question: ");
		String ques = sc.nextLine();
		System.out.println("Enter Option A:");
		String optionA = sc.nextLine();
		System.out.println("Enter Option B:");
		String optionB = sc.nextLine();
		System.out.println("Enter Option C:");
		String optionC = sc.nextLine();
		System.out.println("Enter Option D:");
		String optionD = sc.nextLine();
		
		System.out.println("Enter the correct answer:");
		String ans = sc.nextLine();
		
		Question q = new Question(ques, optionA, optionB, optionC, optionD, ans);
		
		return controller.addQuestion(q);
	}
	
	public Question viewQuestion() {
		System.out.println("Enter question id:");
		int id = sc.nextInt();
		sc.nextLine();
		
		return controller.viewEmployee(id);
	}
	
	public List<Question> viewAllQuestion(){
		return controller.viewAllQuestion();
	}
	
	public boolean deleteQuestion() {
		System.out.println("Enter the id:");
		int id = sc.nextInt();
		sc.nextLine();
		
		return controller.deleteQuestion(id);
	}
	public boolean deleteAllQuestion() {
		return controller.deleteAllQuestion();
	}
	
	
	
	public static void main(String[] args) {
		App app = new App();
		
		boolean loginCond = true;
		while(loginCond) {
			System.out.println("1. Admin Login");
			System.out.println("2. Student Login");
			System.out.println("0. Exit");
			System.out.println("Enter your choice:");
			int choice = app.sc.nextInt();
			app.sc.nextLine();
			
			switch (choice) {
			case 1:
            if(app.adminValidate()) {
            	System.out.println("Admin Login Succesfully");
            	
            	boolean adminCond = true;
            	while(adminCond) {
            		System.out.println("1. Add Question for exam");
            		System.out.println("2: Add multiple question");
            		System.out.println("3. View Question by Id");
            		System.out.println("4. View All Questions");
            		System.out.println("5. Delete Question by Id");
            		System.out.println("6. Delete All Questions");
            		System.out.println("0. Exit ");
            		
            		int adminChoice = app.sc.nextInt();
            		app.sc.nextLine();
            		switch (adminChoice) {
					case 1:{
						if(app.addQuestion()) {
							System.out.println("Question added successfully");
						}else {
							System.out.println("Failed to add Question");
						}
						
						break;
					}
					case 3: {
						Question q = app.viewQuestion();
						if(q!=null) {
							System.out.println(q);
						}else {
							throw new NoQuestionFoundException("Question with this id doesn't exist");
						}
								
					}
					
					case 4: {
						List<Question> data = app.viewAllQuestion();
						for(Question q : data) {
							System.out.println(q);
						}
						break;
					}
					
					case 5:{
						if(app.deleteQuestion()) {
							System.out.println("Deleted successfully");
						}else {
							System.out.println("Failed to delete");
						}
						break;
					}
					
					case 6:{
						if(app.deleteAllQuestion()) {
							System.out.println("All questions deleted");
						}
						else {
							System.out.println("Failed to delete");
						}
						break;
					}
						
					case 0: {
						adminCond = false;
						break;
					}
					default:
						break;
					}
            		
            		
            		
            	}
            }else {
            	System.out.println("Failed to login");
            }
				break;
				
			case 2:{ 
				System.out.println("Employee Validate");
				System.out.println(app.studentValidate());
				System.out.println(TrackStudentId.getStudentId());
				break;
			}
				
			case 0 :{
				loginCond = false;
				System.out.println("Thank you for using the application");
				break;
			}

			default:
				break;
			}
		}
		
	}
	}
