package one;

public class HarshadNiven {
 public static boolean isHarshadNiven(int num)
 {
	 int digit=0,num1=num,sum=0;
	 while(num1>0)
	 {
		 digit=num1%10;
		 sum+=digit;
		 num1/=10;
	 }
	  if(sum!=0&&num%sum==0)
	  {
		 return true;
	  }
	  return false;	  	 
 }
  public static void main(String[] args)
  {
	  boolean result=isHarshadNiven(12);
	  System.out.println(result);
  }
}
