class Dog
{
	int cost;
	String name;
	
	void bark()
	{
		int age=4;
		System.out.println("dog barks");
		age=6;
		System.out.println(age);
		System.out.println(name);
	}
	void run()
	{
		System.out.println("dog is running");
	}
}
public class LaunchOops2
{
	public static void main(String[] args)
	{
		Dog dog=new Dog();
		dog.bark();
		dog.run();
		
		Dog dog2=new Dog();
		dog2.bark();
		dog2.run();
				
	}

}
