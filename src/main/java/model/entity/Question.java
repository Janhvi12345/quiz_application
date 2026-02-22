package model.entity;

public class Question {
private Integer qId;
private String question;
private String optionA;
private String optionB;
private String optionC;
private String optionD;
private String answer;

public Question() {
	
}

public Question(Integer qId, String question, String optionA, String optionB, String optionC, String optionD,
		String answer) {
	this(question, optionA, optionB,optionC, optionD, answer);
	this.qId = qId;
}

public Question(String question, String optionA, String optionB, String optionC, String optionD, String answer) {
	super();
	this.question = question;
	this.optionA = optionA;
	this.optionB = optionB;
	this.optionC = optionC;
	this.optionD = optionD;
	this.answer = answer;
}

public Integer getqId() {
	return qId;
}

public void setqId(Integer qId) {
	this.qId = qId;
}

public String getQuestion() {
	return question;
}

public void setQuestion(String question) {
	this.question = question;
}

public String getOptionA() {
	return optionA;
}

public void setOptionA(String optionA) {
	this.optionA = optionA;
}

public String getOptionB() {
	return optionB;
}

public void setOptionB(String optionB) {
	this.optionB = optionB;
}

public String getOptionC() {
	return optionC;
}

public void setOptionC(String optionC) {
	this.optionC = optionC;
}

public String getOptionD() {
	return optionD;
}

public void setOptionD(String optionD) {
	this.optionD = optionD;
}

public String getAnswer() {
	return answer;
}

public void setAnswer(String answer) {
	this.answer = answer;
}

@Override
public String toString() {
	return "Question [qId=" + qId + ", question=" + question + ", optionA=" + optionA + ", optionB=" + optionB
			+ ", optionC=" + optionC + ", optionD=" + optionD + ", answer=" + answer + "]";
}




}
