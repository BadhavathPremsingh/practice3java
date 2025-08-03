package one;

public class Automorphic {
	public static boolean isAutomorphic(int num)
	{
		int rem=0;
		int num1=(int)Math.pow(num, 2);
	    for(int i=1;i<=1;i++)
	    {
	    	rem=num1%10;
	    }
	    if(rem==num)
	    {
	    	return true;
	    }
	    return false;
    }
public static void main(String[] args)
{
	boolean result=isAutomorphic(3);
	System.out.println(result);
}
}
