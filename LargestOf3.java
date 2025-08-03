package one;
import java.util.*;
import java.lang.Math;
public class LargestOf3 {
	public static int largest(int a,int b,int c,int d)
	{
		int e=Math.max(a,(Math.max(b,(Math.max(c,d)))));
		return e;
	}

	
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();
	   System.out.println(largest(a,b,c,d));
	   sc.close();
	}

}
