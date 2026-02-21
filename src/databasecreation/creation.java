package databasecreation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class creation {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/";
	private static final String username="root";
	private static final String password="rajee@3993";
	private static Connection conn;
	private static PreparedStatement pmst;
	public static void main(String[] args) {
		try {
			Scanner src=new Scanner(System.in);
			Class.forName(driver);
			conn=DriverManager.getConnection(url,username,password);
			System.out.println("enter database name");
			String sql="create database "+src.next();
			pmst=conn.prepareStatement(sql);
			int i= pmst.executeUpdate();
			if(i>0) {
				System.out.println("database created");
			}else {
				System.out.println("database not created");
			}
			pmst.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
