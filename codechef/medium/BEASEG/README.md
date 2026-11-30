# BEASEG

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Leftover Candies

Riya has  **$N$ candy boxes**  arranged in a row and numbered from  **$1$ to $N$**. The $i$-th box contains  **$A_i$ candies**.

She picks all the boxes from  **$L$ to $R$**, where  **$1 \le L \le R \le N$**. She then shares the candies from these boxes among  **$P$ friends**. Each friend gets the  **same number of candies**, and Riya gives out as many as possible. She  **keeps the leftover candies**.

The number of candies Riya keeps is:

$(A_L + A_{L+1} + \cdots + A_R) \bmod P$

Find the  **maximum number of candies**  Riya can keep, and the  **number of ways to pick the boxes**  that give her this maximum. Two ways are different if they have  **different pairs $(L, R)$**.

Each way is considered  **separately**, so checking one does not change the candies in any box.

### Input Format
- The first line contains an integer $T$, the number of test cases.
- The first line of each test case contains two space-separated integers $N$ and $P$, the number of boxes and the number of friends.
- The second line of each test case contains $N$ space-separated integers $A_1, A_2, \ldots, A_N$, the number of candies in each box.
### Output Format

For each test case, print a single line containing two space-separated integers: the  **maximum number of candies**  Riya can keep and the  **number of ways**  to get this maximum.

### Constraints
- $1 \le T \le 10$
- $1 \le N \le 10^5$
- $1 \le P \le 10^9$
- $0 \le A_i \le 10^9$
### Sample 1:
Input
Output

```
4
3 4
1 2 3
3 7
3 6 5
4 100
10 0 20 0
4 5
4 2 3 4
```

```
3 2
6 1
30 2
4 4
```

### Explanation:

 **Test case 1:**  The picks $(1, 1)$, $(2, 2)$, $(3, 3)$, $(1, 2)$, $(2, 3)$ and $(1, 3)$ have $1$, $2$, $3$, $3$, $5$ and $6$ candies. With $4$ friends, Riya keeps $1$, $2$, $3$, $3$, $1$ and $2$ candies respectively. The maximum is  **$3$**, obtained in  **two**  ways.

 **Test case 2:**  With $7$ friends, Riya can keep at most $6$ candies. Picking only the second box, $(2, 2)$, lets her keep $6$. No other pick does, so the maximum is  **$6$**, obtained in  **one**  way.

 **Test case 3:**  All the boxes together have $30$ candies. With $100$ friends, Riya keeps all the candies she picks. To get $30$, she must include both the first and third boxes. The picks $(1, 3)$ and $(1, 4)$ do this, so the maximum is  **$30$**, obtained in  **two**  ways. They are counted separately even though the fourth box is empty.

 **Test case 4:**  With $5$ friends, Riya can keep at most  **$4$**  candies. There are  **four**  ways to do this:

- Picks $(1, 1)$ and $(4, 4)$ each have $4$ candies, so she keeps all of them.
- Picks $(1, 3)$ and $(2, 4)$ each have $9$ candies. Each friend gets $1$, and she keeps $4$.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T16:33:40.355Z  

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

```

---

[View on CodeChef](https://www.codechef.com/problems/BEASEG)