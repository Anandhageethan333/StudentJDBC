package SchoolManagement.StudentService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import SchoolManagement.Entity.Student;

public class StudentService {
	private static Scanner sc=new Scanner(System.in);
	private static String url="jdbc:postgresql://localhost:5432/school";
	private static String user="postgres";
	private static String pswd="1234";
	private static Connection connection;
	
	
	static {
		try {
			Class.forName("org.postgresql.Driver");
			connection=DriverManager.getConnection(url, user, pswd);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
//	Save
	public int save() {
		int res=0;
		System.out.println("Enter Student id");
		int id =sc.nextInt();
		System.out.println("Enter Student name");
		String name=sc.next();
		System.out.println("Enter Student Age");
		int age=sc.nextInt();
		
		String sql="INSERT INTO STUDENT VALUES(?,?,?)";
		try {
			PreparedStatement pstm = connection.prepareStatement(sql);
			pstm.setInt(1, id);
			pstm.setString(2, name);
			pstm.setInt(3, age);
			
			res=pstm.executeUpdate();
			
		} catch (SQLException e) {
			
			e.printStackTrace();
			
		}
		
		return res;
	}
//  Update
	public int update() {
		int res=0;
		
		String sql="update student set age = ? where id=?";
		System.out.println("Enter The ID To Be Updated");
		int id=sc.nextInt();
		System.out.println("Enter The Age To Be Updated ");
		int age=sc.nextInt();
		
		try {
			PreparedStatement pstm=connection.prepareStatement(sql);
			
			pstm.setInt(1, age);
			pstm.setInt(2, id);
			
			res=pstm.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}
	
//	Fetch
	public List<Student> fetchAll(){
		List<Student> list=new ArrayList<Student>();
		String sql="select * from student";
		
		try {
			Statement stm = connection.createStatement();
			ResultSet rs = stm.executeQuery(sql);
				while(rs.next()) {
					list.add(new Student(rs.getInt(1), rs.getString(2), rs.getInt(3)));
				}
		
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return list;
		
	}
	
//	Delete
	
	public int delete() {
		int res =0;
		System.out.println("Enter The Id To Be Deleted");
		int id=sc.nextInt();
		String sql="delete  from student  where id=?";
		
		try {
			PreparedStatement pstm = connection.prepareStatement(sql);
			pstm.setInt(1,id);
			
			res=pstm.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}
//	Close Connection
	
	public void exit(){
		try {
			connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
