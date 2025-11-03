//Array sorting types
//3. insertion sort
import java.util.*;
class main
{
	static void print(int ar[])
	{
		for(int i=0;i<ar.length;i++)
		{
			System.out.print(ar[i]+" ");
		}
	}
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Array Size");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter the Array Elements");
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++)
		{
			
			int pre=arr[i];
			int j=i-1;
			while(j>=0&&arr[j]>pre)
			{
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=pre;
		}
		print(arr);
		
	}
}