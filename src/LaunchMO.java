class Calc
{
	int add(int n1, int n2)
	{
		int res=n1+n2;
		return res;
	}
	int add(int n1, int n2, int n3)
	{
		int res=n1+n2;
		return res;
	}
		float add(float n1, int n2)
	{
		float res=n1+n2;
		return res;
	}
		float add(float n1, float n2, int n3)
		{
			float res=n1=n2+n3;
			return res;
		}
	
}
public class LaunchMO {

	public static void main(String[] args)
	{
		Calc c=new Calc();
		System.out.println(c.add(9,5));
		System.out.println(c.add(4.5f,5));
		System.out.println(c.add(4, 4));
		System.out.println(c.add(4, 4, 4));
		
		

	}

}
