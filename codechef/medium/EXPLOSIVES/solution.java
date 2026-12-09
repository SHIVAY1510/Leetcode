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
	        int m=sc.nextInt();
	        int[] a=new int[n];
	        int[] b=new int[m];
	        for(int i=0;i<n;i++){
	            a[i]=sc.nextInt();
	        }
	        for(int i=0;i<m;i++){
	            b[i]=sc.nextInt();
	        }
	        Arrays.sort(a);
	        Arrays.sort(b);
	        long[] pref=new long[m+1];
	        for(int i=0;i<m;i++){
	            pref[i+1]=pref[i]+b[m-1-i];
	        }
	        int ans=Integer.MAX_VALUE;
	        int low=0;
	        int high=m;
	        while(low<high){
	            int mid=(low+high)/2;
	            if(pref[mid]>=n){
	                high=mid;
	            }else{
	                low=mid+1;
	            }
	        }
	        if(low<=m&&pref[low]>=n){
	            ans=low;
	        }
	        if(ans==Integer.MAX_VALUE){
	           System.out.println(-1);
	        }
	        else{
	            System.out.println(ans);
	        }
	    }
	}
}
