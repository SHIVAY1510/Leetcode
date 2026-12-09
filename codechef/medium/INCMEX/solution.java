import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc=new Scanner(System.in);
	    int t=sc.nextInt();
	    long mod=998244353;
	    while(t-->0){
	        int n=sc.nextInt();
	        int[] a=new int[n];
	        int[] dp=new int[n];
	        Stack<Integer>st=new Stack<>();
	        for(int i=0;i<n;i++){
	            a[i]=sc.nextInt();
	        }
	        long ans=1;
	        for(int i=n-1;i>=0;i--){
	            while(!st.isEmpty()&& a[st.peek()]<=a[i]){
	                st.pop();
	            }
	            if(st.isEmpty()){
	                dp[i]=1;
	            }else{
	                dp[i]=1+dp[st.peek()];
	            }
	            st.push(i);
	            ans=(ans*dp[i])%mod;
	        }
	        System.out.println(ans);
	    }
	}
}
