## Assignment 08

Remi Becker
Nina Ropertz

### 1 The identity of a mapping
a)
Q = {34, 7, 45, 19, 58, 12}
W = {34, 63, 7, 45, 26, 12, 51}

s = 6, k = 16

$s(Q\cup W) = \{7, 12, 19, 26, 34, 45\}$

$\hat{J} = \frac{4}{6} = \frac{2}{3}$

identity of the mapping = $1 - D_{mash}$

$D_{mash} = -\frac{1}{k} \ln \frac{2\hat{J}}{1+\hat{J}}$ 

$D_{mash} = -\frac{1}{16} \ln\frac{2\cdot \frac{2}{3}}{1+\frac{2}{3}} \approx 0.0139$

identity of the mapping =$1 - 0.0139 = 0.9861 = 98.6 \%$ 

b)
$\epsilon = 80 \%$, k = 16, s = 200 

$D_{mash} = 1 - \epsilon = 1 - 0.8 = 0.2$

$D_{mash} = -\frac{1}{k} \ln \frac{2\hat{J}}{1+\hat{J}}$ 

$0.2 = -\frac{1}{16} \ln \frac{2\cdot\frac{x}{200}}{1+\frac{x}{200}}$ 

$-3.2 =\ln\frac{\frac{x}{100}}{1+\frac{x}{200}}$ 

$e^{-3.2} = \frac{\frac{x}{100}}{1+\frac{x}{200}}$ 

$e^{-3.2} \cdot (1 + \frac{x}{200}) =\frac{x}{100}$

$e^{-3.2} + \frac{e^{-3.2}\cdot x}{200} =\frac{x}{100}$

$e^{-3.2} = \frac{x}{100}- \frac{e^{-3.2}\cdot x}{200}$ 

$e^{-3.2} = x \cdot (\frac{1}{100}- \frac{e^{-3.2}}{200})$

$\frac{e^{-3.2} }{(\frac{1}{100}- \frac{e^{-3.2}}{200})} = x$ 

$x \approx 4.161$ 
<div style="page-break-after: always;"></div>

### 2 Breakpoints and refinement by hand
a)
$G_2 = \{1, 2, -4, -3, 5, 6\}$

$G_3 = \{1, 5, 2, 3, 4, 6\}$

$G_2$ has an inversion to $G_1$, the segment of anchors 3 and 4 is reversed in $G_2$ and both are on the reverse complement. 
$G_3$ differs from $G_1$ as anchor 5 is moved from after anchor 4 to between anchor 1 and 2, a single transposition with no inversion. All anchors are on the forward strand.

b)

a minus indicates the reverse strand and $\diamond$ marks a breakpoint between neighboring anchors of G1

| anchor |      1       |      2       |       3       |  4  |      5       |  6  |
| :----: | :----------: | :----------: | :-----------: | :-: | :----------: | :-: |
|  $l$   |     400      |     300      |      250      | 350 |      30      | 500 |
|   G1   |      1       |      2       |       3       |  4  |      5       |  6  |
|   G2   |      1       | 2 $\diamond$ | $\diamond$ -4 | -3  |      5       |  6  |
|   G3   | 1 $\diamond$ | 5$\diamond$  |       2       |  3  | 4 $\diamond$ |  6  |


| Boundary in $G_1$ | Breakpoint | Caused by                                                     |
| ----------------- | ---------- | ------------------------------------------------------------- |
| 1-2               | $\diamond$ | $G_3$ anchors 1, 5, 2 not adjacent                            |
| 2-3               | $\diamond$ | $G_2$ anchors 2, -4, -3 not adjacent                          |
| 3-4               | -          | (-4, -3 are adjacent in reverse orientation so no breakpoint) |
| 4-5               | $\diamond$ | $G_2$ anchors -3, 5; $G_3$ anchors 4, 6 not adjacent          |
| 5-6               | $\diamond$ | $G_3$ anchor 5, 2, 3, 4, 6 not adjacent                       |
$G_1$ is divided into five blocks:

| blocks | anchors | weights |
| ------ | ------- | ------- |
| 1      | 1       | 400     |
| 2      | 2       | 300     |
| 3      | 3, 4    | 600     |
| 4      | 5       | 30      |
| 5      | 6       | 500     |
<div style="page-break-after: always;"></div>

**refined anchors with w = 200:**

smallest block $B_4 = \{5\}$ with weight 30 is removed from M
so the genome orders without anchor 5 become:

$G_1 = \{1, 2, 3, 4, 6\}$
$G_2 = \{1,2, -4, -3, 6\}$
$G_3 = \{1, 2, 3, 4, 6\}$

| anchor |  1  |      2       |       3       |  4  |  6  |
| :----: | :-: | :----------: | :-----------: | :-: | :-: |
|  $l$   | 400 |     300      |      250      | 350 | 500 |
|   G1   |  1  |      2       |       3       |  4  |  6  |
|   G2   |  1  | 2 $\diamond$ | $\diamond$ -4 | -3  |  6  |
|   G3   |  1  |      2       |       3       |  4  |  6  |

| Boundary in $G_1$ | Breakpoint | Caused by                                                     |
| ----------------- | ---------- | ------------------------------------------------------------- |
| 1-2               | -          | -                                                             |
| 2-3               | $\diamond$ | $G_2$ anchors 2, -4, -3 not adjacent                          |
| 3-4               | -          | (-4, -3 are adjacent in reverse orientation so no breakpoint) |
| 4-6               | $\diamond$ | $G_2$ anchors -3, 6                                           |
new blocks:

| refined blocks | original anchors | weight |
| -------------- | ---------------- | ------ |
| 1              | 1, 2             | 700    |
| 2              | 3, 4             | 600    |
| 3              | 6                | 500    |

### 3 Locally collinear blocks in Java
b)

```java
//Output for java Blocks_Becker_Ropertz enterobacteria.txt 20000 
Blocks anchors=119 genomes=3 w=20000
Before refinement: 119 anchors, 66 blocks
block 1: weight 238121, anchors 1 2
block 2: weight 25855, anchors 3
block 3: weight 21001, anchors 4
block 4: weight 248660, anchors 5 6 7 8
block 5: weight 144775, anchors 9
block 6: weight 8743, anchors 10
block 7: weight 51728, anchors 11 12
block 8: weight 1038, anchors 13
block 9: weight 87735, anchors 14 15 16
block 10: weight 40346, anchors 17
block 11: weight 40355, anchors 18
block 12: weight 300, anchors 19
block 13: weight 14548, anchors 20
block 14: weight 6821, anchors 21
block 15: weight 9018, anchors 22
block 16: weight 133520, anchors 23 24 25
block 17: weight 250, anchors 26
block 18: weight 12086, anchors 27
block 19: weight 1194, anchors 28
block 20: weight 1865, anchors 29
block 21: weight 19161, anchors 30
block 22: weight 166922, anchors 31 32 33 34 35 36 37
block 23: weight 5165, anchors 38
block 24: weight 43140, anchors 39 40
block 25: weight 71739, anchors 41
block 26: weight 1486, anchors 42
block 27: weight 24834, anchors 43
block 28: weight 124307, anchors 44 45 46 47
block 29: weight 106579, anchors 48
block 30: weight 39348, anchors 49
block 31: weight 112712, anchors 50 51
block 32: weight 3657, anchors 52
block 33: weight 1613, anchors 53
block 34: weight 2388, anchors 54
block 35: weight 10671, anchors 55
block 36: weight 2488, anchors 56
block 37: weight 1411, anchors 57
block 38: weight 101380, anchors 58 59 60 61
block 39: weight 7598, anchors 62
block 40: weight 507855, anchors 63 64 65 66 67 68
block 41: weight 42345, anchors 69 70
block 42: weight 5512, anchors 71
block 43: weight 93300, anchors 72 73 74
block 44: weight 4621, anchors 75
block 45: weight 232907, anchors 76 77 78 79 80
block 46: weight 163674, anchors 81 82 83 84
block 47: weight 121365, anchors 85 86
block 48: weight 17893, anchors 87
block 49: weight 15064, anchors 88
block 50: weight 217250, anchors 89 90 91 92 93
block 51: weight 9173, anchors 94
block 52: weight 51326, anchors 95
block 53: weight 109859, anchors 96 97 98
block 54: weight 32735, anchors 99
block 55: weight 41842, anchors 100
block 56: weight 30740, anchors 101
block 57: weight 928, anchors 102
block 58: weight 167223, anchors 103 104 105
block 59: weight 120896, anchors 106 107 108
block 60: weight 122535, anchors 109 110 111
block 61: weight 6957, anchors 112
block 62: weight 64977, anchors 113
block 63: weight 69709, anchors 114
block 64: weight 18208, anchors 115
block 65: weight 8187, anchors 116
block 66: weight 78013, anchors 117 118 119
After refinement: 95 anchors, 20 blocks
block 1: weight 238121, anchors 1 2
block 2: weight 25855, anchors 3
block 3: weight 21001, anchors 4
block 4: weight 248660, anchors 5 6 7 8
block 5: weight 144775, anchors 9
block 6: weight 353684, anchors 11 12 14 15 16 17 18 23 24 25
block 7: weight 241309, anchors 27 30 31 32 33 34 35 36 37 39 40
block 8: weight 71739, anchors 41
block 9: weight 24834, anchors 43
block 10: weight 124307, anchors 44 45 46 47
block 11: weight 106579, anchors 48
block 12: weight 39348, anchors 49
block 13: weight 1419166, anchors 50 51 55 58 59 60 61 63 64 65 66 67 68 69 70 72 73 74 76 77 78 79 80 81 82 83 84 85 86 87 88
block 14: weight 378435, anchors 89 90 91 92 93 95 96 97 98
block 15: weight 74577, anchors 99 100
block 16: weight 318859, anchors 101 103 104 105 106 107 108
block 17: weight 122535, anchors 109 110 111
block 18: weight 64977, anchors 113
block 19: weight 69709, anchors 114
block 20: weight 78013, anchors 117 118 119
```

Claude:
A breakpoint arises between two neighboring anchors whenever some genome has them non-adjacent or in a different orientation. A single short or misplaced anchor x between two anchors A and B therefore causes breakpoints on both sides, so A, x and B become three separate blocks. Once x is removed, A and B are adjacent and consistent in all genomes again and merge into one block, so one removal can reduce the number of blocks by two. This repeats along the genomes, so removing only a few light anchors merges many small blocks into long ones. Only the real rearrangements remain as breakpoints, since their blocks are heavy and are not removed.
<div style="page-break-after: always;"></div>

### 4 Overlap, layout and consensus by hand

a)

$f_3 = GGACGCAG$ 

$f_5 = CGCAGGCG$

$f_1 = CAGGCGAT$

$f_4 = GCGATGTG$

$f_2 = TGTGTCTA$

| Overlapping reads | Overlaps | Length |
| ----------------- | -------- | ------ |
| $f_3$ and $f_5$   | CGCAG    | 5      |
| $f_5$ and $f_1$   | CAGGCG   | 6      |
| $f_1$ and $f_4$   | GCGAT    | 5      |
| $f_4$ and $f_2$   | TGTG     | 4      |
| $f_3$ and $f_1$   | CAG      | 3      |
| $f_5$ and $f_4$   | GCG      | 3      |


```mermaid
flowchart LR
  A --> |"3"| C
  A["GGACGCAG"] -->|" 5 "| B["CGCAGGCG "]
  
  B --> |"3"| D
  B -->|" 6 "| C["CAGGCGAT"]
  C --> |"5 "| D["GCGATGTG"]
  D --> |"4"| E["TGTGTCTA"]
  
```


b)

edge u $\rightarrow$ w is implied if there is a path u $\rightarrow$ v $\rightarrow$ w with two other edges.
Is consistent when: $overlap(u,v) + overlap(v,w) - length(v) = overlap(u,w)$ 

edge $f_3 \rightarrow f_1$ is implied by $f_3 \rightarrow f_5$ and $f_5 \rightarrow f_1$, so $f_3 \rightarrow f_1$ is removed  

edge $f_5 \rightarrow f_4$ is implied by $f_5 \rightarrow f_1$ and $f_1 \rightarrow f_4$, so $f_5 \rightarrow f_4$ is removed

path remaining: $f_3 \rightarrow f_5 \rightarrow f_1 \rightarrow f_4 \rightarrow f_2$

```
f3  GGACGCAG
f5     CGCAGGCG
f1       CAGGCGAT
f4          GCGATGTG
f2              TGTGTCTA
```


contig = GGACGCAGGCGATGTGTCTA