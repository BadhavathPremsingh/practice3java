package one;

import java.util.Scanner;

public class Kaprekar {
	public static boolean isKaprekar(long num)
	{
		if(num==1)
		{
			return true;
		}
	 long sqnum=(long)Math.pow(num, 2);
	 String str=String.valueOf(sqnum);
	 int length=str.length();
	 for(int i=1;i<length;i++)
	 {
		 String str1=str.substring(0,i);
		 String str2=str.substring(i);
		 long left=Long.parseLong(str1);
		 long right=Long.parseLong(str2);
		 if(right!=0&& (left+right==num))
		 {
			 return true;
		 }
		 
	 }
	 return false;
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		boolean result=isKaprekar(num);
		System.out.println(result);
		sc.close();
	}

}
