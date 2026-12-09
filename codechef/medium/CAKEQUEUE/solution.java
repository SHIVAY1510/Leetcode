import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    int[][] arr=new int[n][2];
		    for(int i=0;i<n;i++){
		        arr[i][0]=sc.nextInt();
		        arr[i][1]=i+1;
		    }
		    Arrays.sort(arr,(a,b)->{
		        if(a[0]!=b[0])
		          return Integer.compare(a[0],b[0]);
		       return Integer.compare(a[1],b[1]);
		    });
		    for(int i=0;i<n;i++){
		      System.out.print(arr[i][1]+" ");
		    }
		      System.out.println();
		}
	}
}
