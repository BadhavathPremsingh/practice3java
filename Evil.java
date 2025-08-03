package one;
import java.util.*;
public class Evil {
	public static boolean isEvil(int num)
	{
	  int count=0;
	  String strNum=Integer.toBinaryString(num);
	  char arr[]=strNum.toCharArray();
	  for(char arr1:arr)
	  {
		 if(arr1=='1')
		 count++;
	  }
	  if(count%2==0)
	  {
		  
		  return true;
	  }
	  return false;
	}
	public static void main(String[] args)
	{
	  Scanner sc=new Scanner(System.in);
	  int num=sc.nextInt();
	  boolean result=isEvil(num);
	  System.out.println(result);
	  sc.close();
	}

}
