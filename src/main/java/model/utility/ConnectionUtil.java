package model.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionUtil {
static Connection con;

static {
	try {
		FileInputStream fis = new FileInputStream("C:\\Users\\ADMIN\\eclipse-workspace\\a5_test_app\\src\\main\\resources\\config.properties");
		Properties property = new Properties();
		property.load(fis);
		String driver = property.getProperty("driver");
		Class.forName(driver);
		
		String url = property.getProperty("url");
		con = DriverManager.getConnection(url, property);
		
	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}


public static Connection getConnection() {
	return con;
}

public static void closeConnection() {
	try {
		con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

//public static void main(String[] args) {
//	System.out.println(getConnection());
//}
}
