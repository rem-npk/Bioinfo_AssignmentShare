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

```tikz
\begin{document}
\begin{tikzpicture}[>=stealth, line width=0.5pt]

\tikzset{
  box/.style={draw, minimum width=7mm, minimum height=6mm, inner sep=0pt, font=\small},
  gbox/.style={draw=gray, text=gray, minimum width=7mm, minimum height=6mm, inner sep=0pt, font=\small}
}

% \row{number}{style}{c1}{c2}{c3}
\newcommand{\row}[5]{%
  \node[anchor=east] at (-0.25,{-1.1*(#1-1)}) {$f_{#1}=$};
  \node[#2] (r#1c1) at (0,{-1.1*(#1-1)})   {#3};
  \node[#2] (r#1c2) at (0.9,{-1.1*(#1-1)}) {#4};
  \node[#2] (r#1c3) at (1.8,{-1.1*(#1-1)}) {#5};
}

% arrow between neighbouring rows: \hop{srcCol}{srcRow}{tgtCol}{tgtRow}{bendHeight}
% columns 0..2, rows 0..4 (row 0 = f1)
\newcommand{\hop}[5]{%
  \draw[->] ({0.9*#1},{-1.1*#2+0.3}) -- ({0.9*#1},{-1.1*#2+0.3+#5})
    -- ({0.9*#3},{-1.1*#2+0.3+#5}) -- ({0.9*#3},{-1.1*#4-0.3});
}

% arrow around the right side: \route{srcCol}{srcRow}{tgtCol}{tgtRow}{channelX}{upFromSrc}{belowTgt}
\newcommand{\route}[7]{%
  \draw[->] ({0.9*#1},{-1.1*#2+0.3}) -- ({0.9*#1},{-1.1*#2+0.3+#6})
    -- ({#5},{-1.1*#2+0.3+#6})
    -- ({#5},{-1.1*#4-0.3-#7})
    -- ({0.9*#3},{-1.1*#4-0.3-#7})
    -- ({0.9*#3},{-1.1*#4-0.3});
}

\row{1}{box}{1}{2}{3}
\row{2}{box}{4}{5}{6}
\row{3}{box}{7}{4}{5}
\row{4}{box}{3}{8}{4}
\row{5}{box}{5}{9}{1}

% 1: f5 -> f1
\route{2}{4}{0}{0}{2.7}{0.15}{0.35}
% 3: f4 -> f1
\route{0}{3}{2}{0}{3.0}{0.10}{0.15}
% 4: f3 -> f2 and f4 -> f3
\hop{1}{2}{0}{1}{0.12}
\hop{2}{3}{1}{2}{0.20}
% 5: f3 -> f2 and f5 -> f3
\hop{2}{2}{1}{1}{0.30}
\route{0}{4}{2}{2}{2.4}{0.40}{0.18}

\node at (0.9,-5.0) {Reads as chains of 4-mers};

\end{tikzpicture}
\end{document}
```



### 2 Classifying mappings


### 3 A bacterial genome from long reads


### 4 A presence-absence matrix and its sparse form

