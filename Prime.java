package one;

import java.util.Scanner;

public class Prime {
	public static boolean isPrime(int num)
	{
		if(num<=1)
		{
		 return false;
		}
		 if(num>=2)
		 {
			for(int i=2;i<=num/2;i++)
			{
				if(num%2==0)
				{
					return false;
				}
			}
		 }
		 return true;
	}
	public static void main(String[] args)
	{
		 Scanner sc=new Scanner(System.in);
         int num=sc.nextInt();
         boolean result=isPrime(num);
         System.out.println(result);
         sc.close();
	}

}
