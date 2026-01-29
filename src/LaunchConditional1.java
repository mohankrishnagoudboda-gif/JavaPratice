
public class LaunchConditional1 {

	public static void main(String[] args) 
	{
		int age = 22;
		if(age>=18)
		System.out.println("u r adult now ");
		else
			System.out.println("hold on little more");
		if(age>18)
			System.out.println("you are adult now ");
		else
			System.out.println("just turned 18");
		int num=4;
		String result=(num % 2 ==0)? "even": "odd";
		System.out.println(result);
		
		int n1=5;
		int n2=10;
		int n3=15;
		int maxNum=(n1>n2) ? (n1>n3)? n1 : n3 : (n2>n3)? n2 : n3;
		System.out.println(maxNum);
		
			
		
		
		 

	}

}
