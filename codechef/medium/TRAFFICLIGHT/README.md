# TRAFFICLIGHT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Traffic Light

A traffic light works in a cycle: it is green for $G$ seconds, and then red for $R$ seconds. After that, it turns green again, and the cycle repeats forever.

The light turned green at time $0$ seconds.

You arrive at the traffic light at time $T$ seconds. Find the colour of the light when you arrive.

 **Note:**  At the exact moment the light changes colour, it already shows the new colour.

### Input Format
- The first and only line of input will contain three space-separated integers $G$, $R$, and $T$ — the number of seconds the light stays green, the number of seconds it stays red, and the time at which you arrive.
### Output Format

Output `GREEN` if the light is green when you arrive, and `RED` otherwise.

You may print each character of the string in uppercase or lowercase (for example, the strings `GREEN`, `green`, `Green`, and `gReEn` will all be treated as identical).

### Constraints
- $1 \leq G, R, T \leq 100$
### Sample 1:
Input
Output

```
5 3 5
```

```
RED
```

### Explanation:

The light is green from time $0$ until time $5$, when it turns red. You arrive at exactly time $5$, so the light is red.

### Sample 2:
Input
Output

```
3 4 9
```

```
GREEN
```

### Explanation:

The light is green from time $0$ until time $3$, red from time $3$ until time $7$, and green again from time $7$ until time $10$. You arrive at time $9$, so the light is green.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T15:19:02.855Z  

```java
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

```

---

[View on CodeChef](https://www.codechef.com/problems/TRAFFICLIGHT)