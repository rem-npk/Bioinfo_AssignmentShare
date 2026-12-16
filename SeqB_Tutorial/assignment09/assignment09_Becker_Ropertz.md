## Assignment 09

Remi Becker
Nina Ropertz

### 1 A de Bruijn graph by hand

$f_1 = TACAGA$, $f_2 = GATTAG$, $f_3 = CGATTA$, $f_4 = CAGATT$, $f_5 = ATTACA$

k = 4

a)

| k-mer | i     | (r,p) | k-mer | i     | (r,p) |
| ----- | ----- | ----- | ----- | ----- | ----- |
| TACA  | 1     | (1,1) | ATTA  | **5** | (3,3) |
| ACAG  | 2     | (1,2) | CAGA  | **3** | (4,1) |
| CAGA  | 3     | (1,3) | AGAT  | 8     | (4,2) |
| GATT  | 4     | (2,1) | GATT  | **4** | (4,3) |
| ATTA  | 5     | (2,2) | ATTA  | **5** | (5,1) |
| TTAG  | 6     | (2,3) | TTAC  | 9     | (5,2) |
| CGAT  | 7     | (3,1) | TACA  | **1** | (5,3) |
| GATT  | **4** | (3,2) |       |       |       |

```mermaid
flowchart TD

```


### 2 Classifying mappings


### 3 A bacterial genome from long reads


### 4 A presence-absence matrix and its sparse form

