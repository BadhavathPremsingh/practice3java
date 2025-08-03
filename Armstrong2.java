package one;

public class Armstrong2 {
	public static boolean isArmstrong(int num)
	{
		int num2=0,sum=0;
		String str1=Integer.toString(num);
	    int length=str1.length();
	    for(char arr:str1.toCharArray())
	    {
	      num2=arr-'0';
	      sum+=Math.pow(num2, length);
	    }
	    if(sum==num)
	    {
	    	return true;
	    }
	    return false;
	}
	public static void main(String[] args)
	{
		System.out.println(isArmstrong(370));
	}

}
