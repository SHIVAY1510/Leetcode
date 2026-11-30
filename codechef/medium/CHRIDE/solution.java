import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int X=sc.nextInt();
		int P=sc.nextInt();
		int M=sc.nextInt();
		int rides =X;
		if(X<=5){
		    rides=X-1;
		}
		int cost=rides*P;
		if(cost<=M){
		    System.out.print("YES");
		}
		else{
		    System.out.print("NO");
		}

	}
}
