package jdbc;

import java.sql.*;

public class JDBCDemo {

	
	public void readRecords() throws Exception {
		String url = "jdbc:mysql://localhost:3306/jdbcdemo"; 
		String userName = "root";
		String passWord = "root";
		String query = "select * from employee";
		//Connection => Represents connection with database
		//DriverManager => It manages JDBC drivers and helps establish a connection with the database.
		Connection con = DriverManager.getConnection(url,userName,passWord); 
		//Statement => Executes normal SQL queries
		Statement st = con.createStatement();
		//ResultSet => Holds data returned by SELECT queries
		ResultSet rs = st.executeQuery(query); 
		
		while(rs.next()) {
			System.out.println("Id is:" + rs.getInt(1));
			System.out.println("Name is:" + rs.getString(2));
			System.out.println("Salary is:" + rs.getInt(3));
		}
	
		rs.close();
	}
	
	
	public void insertRecords() throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbcdemo"; 
		String userName = "root";
		String passWord = "root";
		String query = "insert into employee values(5,'Rakesh',430000)";
		
		Connection con = DriverManager.getConnection(url,userName,passWord); 
		
		Statement st = con.createStatement();
		
		//executeUpdate() => INSERT, UPDATE, DELETE	, it returns Number of affected rows
		int rows = st.executeUpdate(query); 
		
		System.out.println("the Number Of Rows Affected :" +rows);
	}
	
	public void insertRecordVar() throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbcdemo"; 
		String userName = "root";
		String passWord = "root";
		
		int id = 6;
		String name = "Preethi";
		int salary = 340000;
		//"insert into employee values(5,'Rakesh',430000);";
		String query = "insert into employee values(" +id + ",'" +name+"',"+salary+");";
		
		
		
		
		Connection con = DriverManager.getConnection(url,userName,passWord); 
		
		Statement st = con.createStatement();
		
		//executeUpdate() => INSERT, UPDATE, DELETE	, it returns Number of affected rows
		int rows = st.executeUpdate(query); 
		
		System.out.println("the Number Of Rows Affected :" +rows);
	}
	

	public static void main(String[] args) throws Exception  {
		JDBCDemo demo = new JDBCDemo();
		demo.insertRecordVar();
	}
	
	
}
