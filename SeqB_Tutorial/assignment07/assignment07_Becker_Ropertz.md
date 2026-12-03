
## Assignment 07

Remi Becker
Nina Ropertz

## Part A: Mash in Java

### 1 Sketches

a)

b)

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


