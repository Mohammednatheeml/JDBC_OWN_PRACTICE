package jdbc;

import java.sql.*;
import java.util.Scanner;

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
			System.out.println(" ");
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
	
	public void insertUsingPS() throws Exception{
		
		Scanner sc = new Scanner(System.in);
		String url = "jdbc:mysql://localhost:3306/jdbcdemo"; 
		String userName = "root";
		String passWord = "root";
		System.out.print("Enter Your ID:");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Your Name");
		String name = sc.nextLine();
		System.out.println("Enter your Salary");
		int salary = sc.nextInt();
		//"insert into employee values(5,'Rakesh',430000);";
		String query = "insert into employee values(?,?,?);";
		
		
		
		Connection con = DriverManager.getConnection(url,userName,passWord); 
		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setInt(3, salary);
		
		int rows = ps.executeUpdate();
		
		
		System.out.println("the Number Of Rows Affected :" +rows);
	}
	
	public void delete() throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbcdemo"; 
		String userName = "root";
		String passWord = "root";
		
		int id = 8;
		
		String query = "delete from employee where emp_id ="+id;
		
		
		
		
		Connection con = DriverManager.getConnection(url,userName,passWord); 
		
		Statement st = con.createStatement();
		
		//executeUpdate() => INSERT, UPDATE, DELETE	, it returns Number of affected rows
		int rows = st.executeUpdate(query); 
		
		System.out.println("the Number Of Rows Affected :" +rows);
	}
	
	public void update() throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbcdemo"; 
		String userName = "root";
		String passWord = "root";
		
		
		String query = "update employee set salary=200000 where emp_id = 1";
		
		
		
		
		Connection con = DriverManager.getConnection(url,userName,passWord); 
		
		Statement st = con.createStatement();
		
		//executeUpdate() => INSERT, UPDATE, DELETE	, it returns Number of affected rows
		int rows = st.executeUpdate(query); 
		
		System.out.println("the Number Of Rows Affected :" +rows);
	}
	
	
	public void CallStoredProcedure() throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbcdemo"; 
		String userName = "root";
		String passWord = "root";
		
		Connection conn = DriverManager.getConnection(url, userName, passWord);
		CallableStatement cst = conn.prepareCall("{call getemp()}");
		ResultSet rs = cst.executeQuery(); 
		
		while(rs.next()) {
			System.out.println("Id is:" + rs.getInt(1));
			System.out.println("Name is:" + rs.getString(2));
			System.out.println("Salary is:" + rs.getInt(3));
			System.out.println(" ");
		}
	
		rs.close();
		
	}
	public void CallStoredProcedure1() throws Exception{
		String url = "jdbc:mysql://localhost:3306/jdbcdemo"; 
		String userName = "root";
		String passWord = "root";
		
		int id = 6;
		
		Connection conn = DriverManager.getConnection(url, userName, passWord);
		CallableStatement cst = conn.prepareCall("{call getempbyid1(?)}");
		
		cst.setInt(1, id);
		ResultSet rs = cst.executeQuery(); 
		
		while(rs.next()) {
			System.out.println("Id is:" + rs.getInt(1));
			System.out.println("Name is:" + rs.getString(2));
			System.out.println("Salary is:" + rs.getInt(3));
			System.out.println(" ");
		}
	
		rs.close();
		
	}
	public static void main(String[] args) throws Exception  {
		JDBCDemo demo = new JDBCDemo();
		demo.CallStoredProcedure1();
	}
	
	
}
