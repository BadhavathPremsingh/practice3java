package one;

public class Duck {
	public static boolean isDuck(String num)
	{
	   char arr[]=num.toCharArray();
	   if(arr[0]=='0')
	   {
		   return false;
	   }
	   for(int i=1;i<arr.length;i++)
	   {
		   if(arr[i]=='0')
		   {
			  return true;
		   }
	   }
	   return false;
	}
	public static void main(String[] args)
	{
		boolean result=isDuck("2340");
		System.out.println(result);
    }

}
