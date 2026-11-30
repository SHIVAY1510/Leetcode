# CHSWTCH

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Channel Switching

There are two TV channels, numbered $1$ and $2$. Channel $1$ has $N$ events at times $F_1, F_2, \ldots, F_N$, and channel $2$ has $M$ events at times $C_1, C_2, \ldots, C_M$.

You are watching channel $1$ before any events occur. Whenever an event occurs on the channel you are not watching, you immediately switch to that channel. If an event occurs on the channel you are watching, you do not switch.

You stay on a channel until an event makes you switch. The times for each channel are given in strictly increasing order, and no two events occur at the same time.

Find the  **total number of channel switches**  after all events have occurred.

### Input Format
- The first line contains an integer $T$, the number of test cases.
- The first line of each test case contains two space-separated integers $N$ and $M$, the number of events on channels $1$ and $2$.
- The second line of each test case contains $N$ space-separated integers $F_1, F_2, \ldots, F_N$.
- The third line of each test case contains $M$ space-separated integers $C_1, C_2, \ldots, C_M$.
### Output Format

For each test case, print the total number of channel switches on a separate line.

### Constraints
- $1 \le T \le 2 \times 10^5$
- $1 \le N, M \le 25000$
- $1 \le F_i, C_j \le 10^9$
- The event times in each array are strictly increasing.
- No event time appears in both arrays.
- The sum of $N$ over all test cases does not exceed $2 \times 10^5$.
- The sum of $M$ over all test cases does not exceed $2 \times 10^5$.
### Sample 1:
Input
Output

```
3
3 3
2 7 9
3 5 10
2 2
6 8
1 4
2 1
1 3
5
```

```
3
2
1
```

### Explanation:
- Test case 1: You switch to channel 2 at time 3, back to channel 1 at time 7, and to channel 2 again at time 10. The total number of switches is 3.
- Test case 2: You switch to channel 2 at time 1 and back to channel 1 at time 6. The total number of switches is 2.
- Test case 3: You watch both events on channel 1, then switch to channel 2 at time 5. The total number of switches is 1.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T16:04:04.478Z  

```java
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
		    while(i<n && j<m){
		        if(f[i]<c[j]){
		            if(current !=1){
		                switches++;
		                current=1;
		            }
		            i++;
		        }else{
		            if(current !=2){
		                switches++;
		                current=2;
		            }
		            j++;
		        }
		    }
		    while(i<n){
		        if(current !=1){
		            switches++;
		            current=1;
		        }
		        i++;
		    }
		       while(j<m){
		        if(current !=2){
		            switches++;
		            current=2;
		        }
		        j++;
		}
			System.out.print(switches);
		}
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CHSWTCH)