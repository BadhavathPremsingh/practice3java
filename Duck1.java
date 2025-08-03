package one;

public class Duck1 {
	public static boolean isDuck(int num)
	{
		int firstDigit=num,num2=num,rem=0;
		while(firstDigit>=10)
		{
			firstDigit/=10;
		}
		if(firstDigit==0)
		{
			return false;
		}
		while(num2>0)
		{
			rem=num2%10;
		    if(rem==0)
		    {
		    	return true;
		    } 
		    num2/=10;
		    
		}
		return false;
	    }
	public static void main(String[] args)
	{
	  boolean result=isDuck(120030);
		System.out.println(result);
	}

}
