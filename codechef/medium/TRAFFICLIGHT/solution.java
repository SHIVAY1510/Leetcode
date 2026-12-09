import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] s = br.readLine().trim().split("\\s+");
        int G = Integer.parseInt(s[0]);
        int R = Integer.parseInt(s[1]);
        int T = Integer.parseInt(s[2]);
		if(T % (G + R) < G){
		   System.out.println("GREEN");
		}else{
		    System.out.println("RED");
		}
	}
}
