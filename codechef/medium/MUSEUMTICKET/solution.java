import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t--> 0){
		    int n=sc.nextInt();
		    int[] a=new int[n];
		    for(int i=0;i<n;i++){
		        a[i]=sc.nextInt();
		    }
		    int min=a[0];
		    int sum=0;
		    for(int i=0;i<n;i++){
		        min=Math.min(min,a[i]);
		        sum+=min;
		    }
		    System.out.println(sum);
		}
	}
}
