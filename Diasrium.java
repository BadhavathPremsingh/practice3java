package one;
import java.util.*;
public class Diasrium {
public static boolean isDisarium(int num)
{
	int sum=0,rem=0,num2=num,num3=num,count=0;
	while(num2>0)
	{
		count++;
		num2/=10;
	}
    while(num3>0)
    {
    	rem=num3%10;
    	sum+=(int)Math.pow(rem, count);
    	count--;
    	num3/=10;
    }
    if(sum==num)
    {
    	return true;
    }
    return false;	
}
public static void main(String[] args)
{
	Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    boolean result=isDisarium(num);
    System.out.println(result);
    sc.close();
}
}
