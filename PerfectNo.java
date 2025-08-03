package one;

public class PerfectNo {
	public static boolean isPerfect(int num)
	{
		int factorSum=0;
	 
		 for(int i=1;i<=num/2;i++)
		 {
			 if(num%i==0)
			 {
			   factorSum+=i;
			 }
	  }
		 if(num==factorSum)
		 {
			 return true;
		 }
		 return false;
	  
	}
	public static void main(String[] args)
	{
		System.out.println(isPerfect(5));
	}

}
