package SchoolManagement.Driver;

import java.util.List;
import java.util.Scanner;

import SchoolManagement.Entity.Student;
import SchoolManagement.StudentService.StudentService;

public class StudentDriver {
	
	public static void main(String[] args) {
		StudentService service =new StudentService();
		Scanner sc=new Scanner(System.in);
		boolean flag=true;
		System.out.println("Welcome To Student Menu");
		while(flag){
			System.out.println("Enter 1 To Save Student");
			System.out.println("Enter 2 To Update Student");
			System.out.println("Enter 3 To Fetch Student");
			System.out.println("Enter 4 To Delete Student");
			System.out.println("Enter 5 To Close Student Menu");
			System.out.println("Enter Your Choice ");
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				int save=service.save();
				if(save!=0) {
					System.out.println("Data Saved Successfully");
				}
				break;
				
			case 2:
				int update =service.update();
				if(update!=0) {
					System.out.println("Data Updated Successfully");
				}
				break;
			case 3:
				List<Student> list=service.fetchAll();
				for (Student student : list) {
					System.out.println(student.getId()+"\t"+student.getName()+" \t"+student.getAge());
				}
				
				break;
			case 4:
				
				int delete =service.delete();
				if(delete!=0) {
					System.out.println("Data Deleted Successfully");
				}
				break;
			case 5:
				
				service.exit();
				flag=false;
				System.out.println("You Exit From The Student Menu");
				break;
				
			default:
				System.out.println("Invalid Data ");
				break;
			}
		}
		
	}
}
