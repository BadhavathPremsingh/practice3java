package one;

import java.util.Scanner;

public class Magic {
	public static boolean isMagic(int num)
	{
		int sum1=0,sum2=0,rem1=0,num1=num,rem2=0;
		while(num1>0)
		{
			rem1=num1%10;
			sum1+=rem1;
			num1/=10;
		}
		while(sum1>0)
		{
			rem2=sum1%10;
			sum2+=rem2;
			sum1/=10;
		}
		if(sum2==1)
		{
			return true;
		}
		return false;
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
	    boolean result=isMagic(num);
	    System.out.println(result);
	    sc.close();
	    
	}

}
