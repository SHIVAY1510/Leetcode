import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		String S=sc.next();
		int count =0;
		for(int i=0;i<S.length();i++){
		    char ch=S.charAt(i);
		    if(ch !='A'&& ch !='E'&& ch !='I' && ch !='O' && ch !='U'){
		        count++;
		    }
		}
		    int ans=1;
		    for(int i=1;i<=count;i++){
		        ans=ans*i;
		    }
		    System.out.print(ans);
	}
}
