class Student2
{
	private int age;
	private String name;
	
	public void setAge(int age) {
		this.age = age;
	}
	
	
	public void setName(String name) {
		this.name = name;
	}


	public int getAge() {
		// TODO Auto-generated method stub
		return age;
	}
	String getName()
	{
		return name;
	}
	
	
}
public class LaunchEncap5 {

	public static void main(String[] args)
	{
		Student2 st1=new Student2();
		st1.setAge(99);
		st1.setName("Mohan");
		Student2 st2=new Student2();
		st2.setAge(99);
		st2.setName("mohan");
		System.out.println(st1.getAge());
		System.out.println(st1.getName());
	}

}
