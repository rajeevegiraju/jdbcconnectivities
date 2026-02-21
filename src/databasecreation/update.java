package databasecreation;
import java.security.DrbgParameters.NextBytes;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
public class update {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/creation";
	private static final String username="root";
	private static final String password="rajee@3993";
	private static Connection conn;
	private static PreparedStatement pmst;
	public static void main(String[] args) {
		try {
			Scanner src=new Scanner(System.in);
			Class.forName(driver);
			conn=DriverManager.getConnection(url,username,password);
			
			String sql="update table1 set email=?,password=? where email=?";
			pmst=conn.prepareStatement(sql);
			System.out.println("enter new email:");
			pmst.setString(1, src.next());
			System.out.println("enter new pass:");
			pmst.setString(2,src.next() );
			System.out.println("enter old  email:");
			pmst.setString(3,src.next() );
			
			int i= pmst.executeUpdate();
			if(i>0) {
				System.out.println("data updated");
			}else {
				System.out.println("error while updating");
			}
			pmst.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


}
