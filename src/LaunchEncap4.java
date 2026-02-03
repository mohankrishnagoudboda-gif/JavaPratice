class Employee2
{
	private int id;
	private String name;
	//setter
	void setId(int a)
	{
		this.id=a;
		
	}
	void setName(String n)
	{
		this.name=n;
		
	}
	//getter
	int getId()
	{
		return id;
		
	}
	String getName()
	{
		return name;
	}
}

public class LaunchEncap4 
{

	public static void main(String[] args) 
	{
		Employee2 emp=new Employee2();
		emp.setId(4);
		emp.setName("MOHAN");
		
		System.out.println(emp.getId());
		System.out.println(emp.getName());

	}

}
