package one;
import java.util.Scanner;

public class Spy {
   public static boolean isSpy(int num)
   {
	   int sum=0,product=1,rem=0;
	   while(num>0)
	   {
		   rem=num%10;
		   sum+=rem;
		   product*=rem;
		   num/=10;
	   }
	   if(sum==product)
	   {
		   return true;
	   }
	   return false;
	   
   }
   public static void main(String[] args)
   {
	   Scanner sc=new Scanner(System.in);
	    int num=sc.nextInt();
	    boolean result=isSpy(num);
	    sc.close();
	    System.out.println(result);
   }

}
