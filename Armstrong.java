package one;

public class Armstrong {
   public static boolean isArmstrong(int num)
   {
	  int rem=0,count=0,sum=0;
	  int num2=num;
	  int num3=num;
	  while(num2>0)
	  {
		 count++;   
		 num2/=10;
     }
	  while(num3>0)
	  {
		 rem= num3%10;
		 sum+=Math.pow(rem, count);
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
	   System.out.println(isArmstrong(370));
   }
   
}