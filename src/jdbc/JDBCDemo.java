package jdbc;

import java.sql.*;

public class JDBCDemo {

	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/jdbcdemo"; 
		String userName = "root";
		String passWord = "root";
//		String query = "select * from employee";
//		//Connection => Represents connection with database
//		//DriverManager => It manages JDBC drivers and helps establish a connection with the database.
//		Connection con = DriverManager.getConnection(url,userName,passWord); 
//		//Statement => Executes normal SQL queries
//		Statement st = con.createStatement();
//		//ResultSet => Holds data returned by SELECT queries
//		ResultSet rs = st.executeQuery(query); 
//		
//		while(rs.next()) {
//			System.out.println("Id is:" + rs.getInt(1));
//			System.out.println("Name is:" + rs.getString(2));
//			System.out.println("Salary is:" + rs.getInt(3));
//		}
		try {
            Connection con = DriverManager.getConnection(
                url, userName, passWord
            );

            System.out.println("Database Connected Successfully!");

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
		
		
//		rs.close();
		
	}

}
