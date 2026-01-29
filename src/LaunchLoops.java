
public class LaunchLoops
{

	public static void main(String[] args)
	{
		int i;
		int j;
		int n=4;
		//for(i=0;i<n;i++)
		//{
		//System.out.println("* ");
		//}
		//while(i<n)
		//{
		//	System.out.println("* ");
		//	i++;
		//}
		//do
		//{
		//	System.out.println("* ");
		//	i++;
		//}while(i<n);
		//for(j=0;j<5;j++)
		//{
		//	for(i=0;i<5;i++)
		//	{
		//		System.out.print("* ");
		//	}
		//	System.out.println();
		for(i=0;i<=n;i++)
		{
		for(j=0;j<=n;j++)
		{
			//if(i==0 || j==0 || i==n || i==2)
			//if(i==0 || j==2)
			if((i==0&&j>0&&j<n) || (j==0 &&i>0) || (j==n&&i>0) || i==n/2 )
				
			{
				System.out.print("* ");
			}
			else
			{
				System.out.print("  ");
			}
			
		}
		System.out.println();
	
		}

	}

}
