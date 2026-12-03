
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
//Output for task 1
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

a)


b)

### 3 A tree of six mitochondrial genomes

a)

b)

c)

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
$J(x,y) = \frac{|H(x) \cap H(y)|}{|H(x) \cup H(y)|} = \frac{3}{7}$ 

$S(x \cup y) = \{113, 123, 132, 134\}$ 

$\hat{J}(x,y) = \frac{|\;S(x\cup y)\; \cap \;S(x)\; \cap \;S(y)\;|}{|\;S(x \cup y)\;|} = \frac{1}{4} = 0.25$    

c) 

### 5 The Mash distance

a)

b)

c)


