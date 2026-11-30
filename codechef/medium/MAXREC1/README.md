# MAXREC1

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Maximum Area

Bob has a rectangular garden represented by a grid with  **$N$ rows**  and  **$M$ columns**. Each cell has an  **area of $1$**. Some cells contain grass, while the others are bare.

Bob has hired a gardener, Dev, who agrees to work for free under the following conditions:

- Dev will cut the grass in at most one rectangle.
- The rectangle must consist of all the cells lying in a set of consecutive rows and a set of consecutive columns.
- Every cell in the rectangle must contain grass.

Find the  **maximum area of grass**  that Dev can cut. The area of a rectangle is the  **number of cells**  in it. If the garden has no grass, the answer is  **$0$**.

### Input Format
- The first line contains two space-separated integers $N$ and $M$, the number of rows and columns.
- Each of the next $N$ lines contains $M$ space-separated integers. The $j$-th integer on the $i$-th of these lines is $grid[i][j]$. $grid[i][j] = 1$ means the cell contains grass. $grid[i][j] = 0$ means the cell is bare.
### Output Format

Print a single integer: the maximum area of grass that Dev can cut.

### Constraints
- $1 \le N, M \le 2000$
- $grid[i][j] \in \{0, 1\}$
### Subtasks
- 30 points : $1 \leq N,M \leq 200$
- 70 points : $1 \leq N,M \leq 2000$
### Sample 1:
Input
Output

```
2 2
1 0 
0 1

```

```
1
```

### Explanation:

The cells containing grass, $(0, 0)$ and $(1, 1)$, touch only at a corner. No rectangle can contain both without also containing a bare cell. Dev can cut either one, for an area of $1$.

### Sample 2:
Input
Output

```
4 5
1 0 0 0 0 
1 1 1 1 1 
1 0 0 1 1 
1 0 0 1 1

```

```
6
```

### Explanation:

The largest rectangle has its top-left cell at $(1, 3)$ and its bottom-right cell at $(3, 4)$. It has $3$ rows and $2$ columns, so its area is $6$.

### Sample 3:
Input
Output

```
2 3
0 0 0
0 0 0
```

```
0
```

### Explanation:

There is no grass to cut.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T16:22:50.666Z  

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
		int n=sc.nextInt();
		int m=sc.nextInt();
		int[] height=new int[m];
		int[] stack=new int[m+1];
		int ans=0;
		for(int i=0;i<n;i++){
		    for(int j=0;j<m;j++){
		        int x=sc.nextInt();
		        if(x==1){
		            height[j]++;
		        }else{
		            height[j]=0;
		        }
		    }
		    int top=-1;
		    for(int j=0;j<=m;j++){
		        int cur=(j==m)?0:height[j];
		        while(top>=0 && height[stack[top]]>cur){
		            int h=height[stack[top--]];
		            int width=(top==-1)?j:j-stack[top]-1;
		            ans=Math.max(ans,h*width);
		        }
		        stack[++top]=j;
		    }
		}
		System.out.println(ans);
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/MAXREC1)