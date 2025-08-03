package one;

import java.util.Scanner;

public class Happy {
	public static boolean isHappy(int num)
	{
		int sum=0;
		while(num!=1&&num!=4)
		{
      while(num>0)
      {
    	 int rem=0;
    	 rem=num%10;
    	 int sqrem=(int)Math.pow(rem, 2);
    	 sum+=sqrem;
    	 num/=10;
      }
         num=sum;
		}
		if(num==1)
		{
			return true;
		}
		return false;
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		boolean result=isHappy(num);
		System.out.println(result);
		sc.close();
	}
	

}
