# EXPLOSIVES

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Explosives

There are $N$ targets on a number line. The $i$-th target is at coordinate $A_i$; several targets may share a coordinate.

You also have $M$ explosives, the $j$-th of which has power $B_j$. Each explosive can be used at most once. When you use an explosive of power $X$, you choose exactly one of the following effects:

- destroy every remaining target whose coordinate is at most $X$; or
- destroy any $X$ remaining targets of your choice (if fewer than $X$ targets remain, all of them are destroyed).

Find the minimum number of explosives you need to use to destroy all $N$ targets, or report that this is impossible even if you use all of them.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- Each test case consists of three lines of input. The first line of each test case contains two space-separated integers $N$ and $M$ — the number of targets and the number of explosives. The second line contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$ — the coordinates of the targets. The third line contains $M$ space-separated integers $B_1, B_2, \ldots, B_M$ — the powers of the explosives.
### Output Format

For each test case, output on a new line the minimum number of explosives needed to destroy all the targets, or $-1$ if it is impossible.

### Constraints
- $1 \leq T \leq 10^4$
- $1 \leq N, M \leq 2 \cdot 10^5$
- $1 \leq A_i \leq N$
- $1 \leq B_j \leq N$
- The sum of $N$ over all test cases does not exceed $2 \cdot 10^5$.
- The sum of $M$ over all test cases does not exceed $2 \cdot 10^5$.
### Sample 1:
Input
Output

```
4
3 2
1 2 3
3 1
5 3
1 1 1 5 5
3 1 1
4 2
4 4 4 4
1 2
4 3
4 4 3 4
2 2 3
```

```
1
2
-1
2
```

### Explanation:

 **Test case $1$:**  The explosive of power $3$ destroys every target at coordinate at most $3$, which is all of them.

 **Test case $2$:**  A single explosive destroys at most $3$ targets, so one is not enough. With two: use an explosive of power $1$ to destroy every target at coordinate at most $1$ (three targets), then the explosive of power $3$ to destroy the two targets at coordinate $5$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T16:17:52.264Z  

```java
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

```

---

[View on CodeChef](https://www.codechef.com/problems/EXPLOSIVES)