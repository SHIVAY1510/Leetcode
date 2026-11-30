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
		while(t-->0){
		    int n=sc.nextInt();
		    long p=sc.nextInt();
		    TreeMap<Long,Long> map=new TreeMap<>();
		    map.put(0L,1L);
		    long sum=0;
		    long max=0;
		    long count=0;
		    for(int i=0;i<n;i++){
		        sum=(sum+sc.nextLong()%p)%p;
		        long best=sum;
		        long ways=map.get(0L);
		        Long next=map.higherKey(sum);
		        if(next!=null){
		            long value=sum-next+p;
		            if(value>best){
		                best=value;
		                ways=map.get(next);
		            }
		        }
		        if(best>max){
		            max=best;
		            count=ways;
		        }else if(best==max){
		            count+=ways;
		        }
		        map.put(sum,map.getOrDefault(sum,0L)+1);
		    }
		    System.out.println(max+" "+count);
		}
	}
}
