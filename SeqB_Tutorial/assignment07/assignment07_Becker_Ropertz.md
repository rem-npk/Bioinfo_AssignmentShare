
## Assignment 07

Remi Becker
Nina Ropertz

## Part A: Mash in Java

### 1 Sketches

a) Java Code written by Claude

b)
A = GATACAGGTC
s =4

3-mers: \{ GAT, ATA, TAC, ACA, CAG, AGG, GGT, GTC\}

G-C
A-T

canonical = k-mer compared to reverse complement, which ever comes first in the alphabet

A = 0, C = 1, G = 2, T = 3

$x(ATC) = 0\cdot 4^2 + 3 \cdot 4^1 + 1 \cdot 4^0 = 13$
$2654435761\cdot x \mod 4^k$ for $k=3\rightarrow\; 4^k = 64\;$ 
$2654435761 \mod 64 = 49 \Rightarrow \text{ the hash is } 49 \cdot x \mod 64$

| k-mer | reverse complement | canonical | x   | 49*x | hash (mod 64) |
| ----- | ------------------ | --------- | --- | ---- | ------------- |
| GAT   | TAG -> ATC         | ATC       | 13  | 637  | 61            |
| ATA   | ATA -> TAT         | ATA       | 12  | 588  | 12            |
| TAC   | CAT -> GTA         | GTA       | 44  | 2156 | 44            |
| ACA   | ACA -> TGT         | ACA       | 4   | 196  | 4             |
| CAG   | GAC -> CTG         | CAG       | 18  | 882  | 50            |
| AGG   | GGA -> CCT         | AGG       | 10  | 490  | 42            |
| GGT   | TGG -> ACC         | ACC       | 5   | 245  | 53            |
| GTC   | CTG -> GAC         | GAC       | 33  | 1617 | 17            |
for s = 4, \{4, 12, 17, 42\} identical to the output of our program
<div style="page-break-after: always;"></div>


```java 
//Output for 'java Mash_Becker_Ropertz 3 4 test' after task 1
Mash k=3 s=4 genomes=2
Sketches (the five smallest values):
A            4 values: 4 12 17 42
B            4 values: 4 8 12 16
Shared values of the merged sketches:
A                 -      0
B                 0      -
Mash distances:
2
A            0,0000 0,0000
B            0,0000 0,0000
```

### 2 The Jaccard index and the Mash distance

a) Code written by Claude

b)
by hand for test:
S(A) = \{4, 12, 17, 42\}
S(B) = \{4, 8, 12, 16\}

$S(A\cup B) = \{4, 8, 12, 16\}$

$\hat{J}(A,B) = \frac{|{4, 12}|}{|4,8,12,16|} = \frac{2}{4}= 0.5$ 

$D_{mash}(A,B) = -\frac{1}{k} log \frac{2\hat{J}(A,B)}{1 + \hat{J}(A,B)} = - \frac{1}{3} log\frac{2\cdot 0.5}{1 + 0.5} = 0.1352$

```java
//Output for 'java Mash_Becker_Ropertz 3 4 test' after task 2
Mash k=3 s=4 genomes=2
Sketches (the five smallest values):
A            4 values: 4 12 17 42
B            4 values: 4 8 12 16
Shared values of the merged sketches:
A                 -      2
B                 2      -
Mash distances:
2
A            0,0000 0,1352
B            0,1352 0,0000
```

$\Rightarrow$ so the mash distance by hand and by our program are the same.
<div style="page-break-after: always;"></div>


### 3 A tree of six mitochondrial genomes

a)
```java
//Output for 'java Mash_Becker_Ropertz 11 1000 genomes' after task 2
Mash k=11 s=1000 genomes=6
Sketches (the five smallest values):
bonobo       1000 values: 166 276 332 504 624
chimpanzee   1000 values: 332 352 504 736 748
gorilla      1000 values: 93 172 332 624 736
human        1000 values: 109 700 736 748 1105
mouse        1000 values: 0 109 208 436 736
orangutan    1000 values: 18 72 86 104 288
Shared values of the merged sketches:
bonobo            -    509    215    251     41    141
chimpanzee      509      -    197    248     39    126
gorilla         215    197      -    209     41    124
human           251    248    209      -     49    145
mouse            41     39     41     49      -     34
orangutan       141    126    124    145     34      -
Mash distances:
6
bonobo       0,0000 0,0358 0,0944 0,0830 0,2310 0,1271
chimpanzee   0,0358 0,0000 0,1010 0,0839 0,2354 0,1361
gorilla      0,0944 0,1010 0,0000 0,0966 0,2310 0,1374
human        0,0830 0,0839 0,0966 0,0000 0,2155 0,1248
mouse        0,2310 0,2354 0,2310 0,2155 0,0000 0,2474
orangutan    0,1271 0,1361 0,1374 0,1248 0,2474 0,0000
```

The right k-value depends on the size of the genome. The goal is that a given k-mer occurs in a genome by chance only with small probability q. For n approx. 16500:
$$
k = log_4 \frac{n(1-q)}{q}\\
q = \frac{n}{(n+4^k)} \\
q_{11} = \frac{16500}{(16500 + 4^{11})}= 0.0039\\
q_{10} = \frac{16500}{16500 + 4^{10}} = 0.015
$$
So for k = 11 a random k-mer hits the genome with probability of about 0.4 %. At k = 10 it is a probability of 1.5 %, many shared k-mers would be chance matches. For a larger k, more k-mers are destroyed by a single mutation, so the Jaccard index of related genomes drops and the estimate becomes less sensitive. So k = 11 is roughly the smallest k for which chance matches are negligible.   
<div style="page-break-after: always;"></div>


b)

![mash_genomes_NJ_tree.png](mash_genomes_NJ_tree.png)

The tree was computed with SplitsTree. It matches the accepted relationships among the apes. Bonobo and chimpanzee form the Pan clade. Their mash distance of 0.036 is the smallest in the matrix. Human is the sister of the Pan clade, so human, chimpanzee and bonobo form one group. Gorilla branches off next, and orangutan is the most distant ape. 
Mouse is the outgroup. It sits on the longest branch 0.171 and its distance to all apes are the largest. Because NJ produces an unrooted tree, mouse appears next to orangutan. Rooting at the mouse branch would give the accepted topology. 

c)
```java
//Output for 'java Mashed_Becker_Ropertz 11 100 genomes'
Mash k=11 s=100 genomes=6
Sketches (the five smallest values):
bonobo       100 values: 166 276 332 504 624
chimpanzee   100 values: 332 352 504 736 748
gorilla      100 values: 93 172 332 624 736
human        100 values: 109 700 736 748 1105
mouse        100 values: 0 109 208 436 736
orangutan    100 values: 18 72 86 104 288
Shared values of the merged sketches:
bonobo            -     50     26     27      5     15
chimpanzee       50      -     19     28      3     14
gorilla          26     19      -     19      4     15
human            27     28     19      -      6     17
mouse             5      3      4      6      -      4
orangutan        15     14     15     17      4      -
```
<div style="page-break-after: always;"></div>

``` java
Mash distances:
6
bonobo       0,0000 0,0369 0,0805 0,0777 0,2138 0,1222
chimpanzee   0,0369 0,0000 0,1038 0,0752 0,2585 0,1276
gorilla      0,0805 0,1038 0,0000 0,1038 0,2332 0,1222
human        0,0777 0,0752 0,1038 0,0000 0,1980 0,1123
mouse        0,2138 0,2585 0,2332 0,1980 0,0000 0,2332
orangutan    0,1222 0,1276 0,1222 0,1123 0,2332 0,0000
```

For s=100, NJ with SplitsTree:

![mash_genomes_NJ_s_100.png](mash_genomes_NJ_s_100.png)
The number of shared values for s = 100 is roughly 1/10 as for s = 1000. In comparison of the trees, for s = 100, human is placed on its own branch outside the other apes and gorilla is grouped with bonobo and chimpanzee instead. This is wrong as human belongs with the African apes. Mouse is still the outgroup, but human is now equally basal. This can be explained by the larger error of $\hat{J}$. $\hat{J}$ is estimated from only s values, so the error shrinks with $\frac{1}{\sqrt{s}}$. For $\hat{J}\approx 0.25$, the standard error is about $\sqrt{\frac{0.25\cdot 0.75}{1000}} \approx 0.014$ for s = 1000, but $\approx 0.043$ for s = 100, so three times larger.  Because the distances among the great apes lie between 0.08 and 0.13, they differ from each other only by the same size as the noise at s = 100 is. So the NJ order among human, gorilla and the Pan clade can flip and human is wrongly the most basal ape in s = 100. As the distance to mouse is larger than the noise, it is placed correctly in both trees. A small s is sufficient for large but not for fine differences. 
<div style="page-break-after: always;"></div>

## Part B: Sketches and distances by hand

### 4 A sketch by hand

x = ACGAGTAAG ; y = TCGAGCAAG
k = 3 and s = 4

A = 1, C = 2, G = 3, T = 4

a) + b)

| K(x) | H(x) | K(y) | H(y) |
| ---- | ---- | ---- | ---- |
| ACG  | 123  | TCG  | 423  |
| CGA  | 231  | CGA  | 231  |
| GAG  | 313  | GAG  | 313  |
| AGT  | 134  | AGC  | 132  |
| GTA  | 341  | GCA  | 321  |
| TAA  | 411  | CAA  | 211  |
| AAG  | 113  | AAG  | 113  |
$H(x)\cap H(y) = \{113, 231, 313\}$

$|H(x) \cup H(y)| =|H(x)| + |H(y)| - |H(x) \cap H(y)| = 7+7-3 = 11$ 

$J(x,y) = \frac{|H(x) \cap H(y)| } {|H(x) \cup H(y)|} = \frac{3}{11}$

$S(x) = \{113, 123, 134, 231\}$

$S(y) = \{113, 132, 211, 231\}$

$S(x \cup y) = \{113, 123, 132, 134\}$ 

$\hat{J}(x,y) = \frac{|\;S(x\cup y)\; \cap \;S(x)\; \cap \;S(y)\;|}{|\;S(x \cup y)\;|} = \frac{1}{4} = 0.25$    

c) 
$S(x) \cap S(y) = \{113, 231\}$

$S(x) \cup S(y) = \{113,123,132,134,211, 231\}$

$J(S(x),S(y)) = \frac{|\;S(x)\;\cap\; S(y)\;|}{|\;S(x)\;\cup\; S(y)\;|} = \frac{2}{6} = \frac{1}{3}$ 

$J(S(x), S(y))$ counts 231 as shared that $\hat{J}(x,y)$ does not, because it is larger than the fourth smallest value of the union. The merged sketch is the s smallest values of the union $H(x) \cup H(y)$, which is a random sample of that union. Beyond the cutoff 134 we only know a value if it happens to appear in one of the sketches. A value like 231 that shows up in both is over-represented, and if counted would bias the estimate upward. 

$\hat{J}$ equals J when the merged sketch is the whole union, so when s $\geq |H(x) \cup H(y)| = 11$. For s = 11 the sketches contain all hash values, so $\hat{J} = \frac{3}{11} = J$.  

### 5 The Mash distance

a)
$k = 21$

$D_{mash} (A,B) = -\frac{1}{k}\log\frac{2\hat{J}(A,B)}{1+\hat{J}(A,B)}$

$D_{mash}(\hat{J}=1) = -\frac{1}{21}\log\frac{2\cdot 1}{1+1} = 0$

$D_{mash}(\hat{J}=0.5) = -\frac{1}{21}\log\frac{2\cdot 0.5}{1+0.5} = -\frac{1}{21}\log \frac{1}{1.5} = 0.0193$

$D_{mash}(\hat{J}=0.1) = -\frac{1}{21}\log\frac{2\cdot 0.1}{1+0.1} = -\frac{1}{21}\log \frac{0.2}{1.1} = 0.0812$ 

b)
$\hat{J}(A,B)$ for mash distance of 0.05:

$0.05 = -\frac{1}{k}\log\frac{2\hat{J}(A,B)}{1+\hat{J}(A,B)}$

$-0.05\cdot k = \log\frac{2\hat{J}(A,B)}{1+\hat{J}(A,B)}$ 

$e^{-0.05\cdot k} = \frac{2\hat{J}(A,B)}{1+\hat{J}(A,B)}$

$e^{-0.05\cdot k} \cdot (1+\hat{J}(A,B)) = 2\hat{J}(A,B)$

$e^{-0.05\cdot k} + e^{-0.05\cdot k}\cdot\hat{J}(A,B) = 2\hat{J}(A,B)$

$e^{-0.05\cdot k} = 2\hat{J}(A,B)-e^{-0.05\cdot k}\cdot\hat{J}(A,B)$

$e^{-0.05\cdot k} = \hat{J}(A,B)(2-e^{-0.05\cdot k})$ 

$\frac{e^{-0.05\cdot k}}{(2-e^{-0.05\cdot k})} = \hat{J}(A,B)$ 

$\hat{J}(A,B) = \frac{e^{-0.05\cdot 21}}{(2-e^{-0.05\cdot 21})} \approx 0.212$   

How many of the s = 1000 values of the merged sketches shared:

$0.212 = \frac{x}{1000}$

$x = 212$

$\Rightarrow$ 212 of the 1000 values of the merged sketches are shared.
<div style="page-break-after: always;"></div>

c)
Minimum of 1 shared value for s = 1000

$\hat{J} = \frac{1}{1000} = 0.001$

$D_{mash} = -\frac{1}{21} \log{\frac{2\hat{J}}{1+\hat{J}}}$

$D_{mash} = -\frac{1}{21} \log{\frac{2\cdot 0.001}{1+0.001}} \approx 0.296$

This means for distantly related genomes, that there is a ceiling on resolvable distances. The largest distance the sketch can report is 0.3, with D = 1 for 0 shared values, nothing between 0.296 and 1 is reported. This means distant genomes look equally distant, as pairs whose true distance would be above roughly 0.3 normally share 0 values, so they would end up at D = 1 and can't be told apart. A larger s lowers the smallest resolvable $\hat{J}$ logarithmically. For s = 10000 $D_{mash} \approx 0.41$.  








