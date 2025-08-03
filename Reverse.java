package one;

import java.util.Scanner;

public class Reverse {
	public static int reverse(int num)
	{
		int rem=0,sum=0,rev=0;
		while(num>0)
		{
	     rem=num%10;
	     rev=rev*10+rem;
	     sum+=rem;
	     num/=10;
	}
		System.out.println(sum);
		return rev;	
		
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int result=reverse(num);
		System.out.println(result);
		sc.close();
	}

}
