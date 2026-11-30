import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m=sc.nextInt();
		int[] height=new int[m];
		int[] stack=new int[m+1];
		int ans=0;
		for(int i=0;i<n;i++){
		    for(int j=0;j<m;j++){
		        int x=sc.nextInt();
		        if(x==1){
		            height[j]++;
		        }else{
		            height[j]=0;
		        }
		    }
		    int top=-1;
		    for(int j=0;j<=m;j++){
		        int cur=(j==m)?0:height[j];
		        while(top>=0 && height[stack[top]]>cur){
		            int h=height[stack[top--]];
		            int width=(top==-1)?j:j-stack[top]-1;
		            ans=Math.max(ans,h*width);
		        }
		        stack[++top]=j;
		    }
		}
		System.out.println(ans);
	}
}
