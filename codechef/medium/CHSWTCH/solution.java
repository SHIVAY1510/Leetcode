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
		    int m=sc.nextInt();
		    int[] f=new int[n];
		    int[] c=new int[m];
		    for(int i=0;i<n;i++){
		        f[i]=sc.nextInt();
		    }
		    for(int j=0;j<m;j++){
		        c[j]=sc.nextInt();
		    }
		    int i=0,j=0;
		    int current=1;
		    int switches=0;
		    while(i<n || j<m){
		        int channel;
		        if(j==m||(i<n && f[i]<c[j])){
		            channel=1;
		            i++;
		        }else{
		            channel=2;
		            j++;
		        }
		        if(current !=channel){
		            switches++;
		            current=channel;
		        }
		    }
			System.out.println(switches);
		}
	}
}
