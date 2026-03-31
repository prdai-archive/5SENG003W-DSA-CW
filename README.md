# directed graph acyclicity checker

checks if a directed graph is acyclic using sink elimination. prints each removal step and a cycle if one exists.

## build

```bash
javac -d out src/*.java
```

## run

```bash
java -cp out Main tests/acyclic/a_40_0.txt
java -cp out Main tests/cyclic/c_40_0.txt
```

## input format

```
<number of nodes>
<from> <to>
<from> <to>
...
```

## output

- lists nodes in discovery order
- prints each sink removal step
- reports acyclic or cyclic
- if cyclic, prints the cycle
- prints time taken in ms
