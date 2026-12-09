import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int R=sc.nextInt();
		int G=sc.nextInt();
		int T=sc.nextInt();
		int c=G+R;
		int rem=T%c;
		if(rem>=G){
		   System.out.println("RED");
		}else{
		    System.out.println("GREEN");
		}
	}
}
