package one;

public class Neon {
 public static boolean isNeon(int num)
 {
	 int rem=0,sum=0;
	int numsq=(int)Math.pow(num,2);
	while(numsq>0)
	{
	 rem=numsq%10;
	 sum+=rem;
	 numsq/=10;
	}
	if(sum==num)
	{
		return true;
	}
	return false;
 }
 public static void main(String[] args)
 {
	boolean result=isNeon(1);
	System.out.println(result);
 }

}
