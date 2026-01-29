class Student
{
	int id;
	String name;
	double age;
	
	void sleep()
	{
		System.out.println("student is sleeping");
	}
	
	void study()
	{
		System.out.println("student must study");
	}
}
public class LaunchOops1
{

	public static void main(String[] args)
	{
		Student stu=new Student();
		stu.sleep();
		stu.study();
		

	}

}
