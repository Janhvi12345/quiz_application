\# Quiz Management System (MVC Architecture)



A Java-based Quiz Management System developed using the \*\*MVC (Model–View–Controller)\*\* architecture.  

The application supports multiple entities such as Admin, Student, Question, and Result, and demonstrates clean backend design using Java and JDBC.



---



\## 📌 Features



\- Admin can add, update, and manage quiz questions

\- Students can take quizzes

\- Automatic evaluation of answers

\- Result generation and display

\- Role-based flow (Admin / Student)

\- MVC architecture implementation

\- Console-based application



---



\## 🧠 MVC Architecture Overview



\- \*\*Model / Entity\*\*

&nbsp; - Admin

&nbsp; - Student

&nbsp; - Question

&nbsp; - Result



\- \*\*Controller\*\*

&nbsp; - Handles application logic

&nbsp; - Manages interaction between View and Model



\- \*\*View\*\*

&nbsp; - Console-based user interaction

&nbsp; - Displays menus, questions, and results



---



\## 🛠️ Technologies Used



\- Java (JDK 8+)

\- JDBC

\- PostgreSQL / MySQL

\- Eclipse IDE

\- Git \& GitHub



---



\## 📂 Project Structure

quiz\_management\_system

├── src/

│ ├── entity/

│ │ ├── Admin.java

│ │ ├── Student.java

│ │ ├── Question.java

│ │ └── Result.java

│ ├── controller/

│ ├── view/

│ └── Main.java

├── .gitignore

├── README.md

└── lib/

└── jdbc-driver.jar





---



\## ⚙️ Prerequisites



\- Java JDK installed

\- Database installed and running

\- JDBC Driver added to project

\- Eclipse IDE (or any Java IDE)



---



\## 🚀 How to Run the Project



1\. Clone the repository:

&nbsp;  ```bash

&nbsp;  git clone https://github.com/your-username/quiz\_management\_system.git

2\. Open the project in Eclipse.



3\. Add JDBC driver to the build path.



4\. Configure database credentials in DAO / controller classes.



5\. Run Main.java

