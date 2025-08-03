package one;

public class Composite {
	public static boolean isComposite(int num)
	{
		if(num<=1)
		{
			return false;
		}
	/*	else if(num==2||num==3)
		{
			return false;
		}*/
		for(int i=2;i<=num/2;i++)
		{
		  if(num%i==0)
		  {
			  return true;
		  }
		}
		return false;
		
	}
	public static void main(String[] args)
	{
	  System.out.println(isComposite(3));
	}

}
