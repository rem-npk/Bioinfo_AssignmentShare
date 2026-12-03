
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

$x(GAT) = 0\cdot 4^2 + 3 \cdot 4^1 + 1 \cdot 4^0 = 13$
$2654435761\cdot x \mod 4^k$ for $k=3, 4^k = 64\;$ 
$2654435761 \mod 64 = 49 \Rightarrow \text{ the hash is } 49 \cdot \mod 64$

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
```java 
//Output for 'java Mash_Becker_Ropertz 3 4 test' after task 1
ash k=3 s=4 genomes=2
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

$S(A\cap B) = \{4, 8, 12, 16\}$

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

### 3 A tree of six mitochondrial genomes

a)
```java
//Output for 'java Mash_Becker_Ropertz 11 1000 genome' after task 2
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

The right k-value depends on the size of the genome. For n approx. 16500
$$
k = log_a \frac{n(1-q)}{q}\\
q = \frac{n}{(n+4^k)} \\
q_{11} = \frac{16500}{(16500 + 4^{11})}= 0.0039\\
q_{10} = \frac{16500}{16500 + 4^{10}} = 0.015
$$
So for k = 11 a random k-mer hits the genome with probability of about 0.4 %. At k = 10 it is a probability of 1.5 %, many shared k-mers would be chance matches. For a larger k, more k-mers are destroyed by a single mutation, so the Jaccard index of related genomes drops and the estimate becomes less sensitive. So k = 11 is roughly the smallest k for which chance matches are negligible.

b)

![mash_genomes_NJ_tree.png](mash_genomes_NJ_tree.png)
==🔴Theoretical questions==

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
Mash distances:
6
bonobo       0,0000 0,0369 0,0805 0,0777 0,2138 0,1222
chimpanzee   0,0369 0,0000 0,1038 0,0752 0,2585 0,1276
gorilla      0,0805 0,1038 0,0000 0,1038 0,2332 0,1222
human        0,0777 0,0752 0,1038 0,0000 0,1980 0,1123
mouse        0,2138 0,2585 0,2332 0,1980 0,0000 0,2332
orangutan    0,1222 0,1276 0,1222 0,1123 0,2332 0,0000
```

For s=100 NJ with SplitsTree:

![mash_genomes_NJ_s_100.png](mash_genomes_NJ_s_100.png)
The number of shared values for s = 100 is roughly 1/10 as for s = 1000. ==🔴TREE Comparison==
## Part B: Sketches and distances by hand

### 4 A sketch by hand

x = ACGAGTAAG ; y = TCGAGCAAG
k = 3 and s = 4

A = 1, C = 2, G = 3, T = 4

a) + b)

| K(x) | H(x) | S(x) | K(y) | H(y) | S(y) |
| ---- | ---- | ---- | ---- | ---- | ---- |
| ACG  | 123  | 113  | TCG  | 423  | 113  |
| CGA  | 231  | 123  | CGA  | 231  | 132  |
| GAG  | 313  | 134  | GAG  | 313  | 211  |
| AGT  | 134  | 231  | AGC  | 132  | 231  |
| GTA  | 341  | 313  | GCA  | 321  | 313  |
| TAA  | 411  | 341  | CAA  | 211  | 321  |
| AAG  | 113  | 411  | AAG  | 113  | 423  |

$J(x,y) = \frac{|H(x) \cap H(y)| } {|H(x) \cup H(y)|} = \frac{3}{7}$

$S(x \cup y) = \{113, 123, 132, 134\}$ 

$\hat{J}(x,y) = \frac{|\;S(x\cup y)\; \cap \;S(x)\; \cap \;S(y)\;|}{|\;S(x \cup y)\;|} = \frac{1}{4} = 0.25$    

c) 

### 5 The Mash distance

a)

b)

c)


