# 0-1 Knapsack Solver (Dynamic Programming)

    This project implements a complete 0-1 Knapsack solver in Java using Dynamic Programming.  
It also includes a small experiment runner able to load multiple benchmark instances, evaluate each one, compare results against the official optimal solutions, and report correctness and execution times.

The implementation supports both easy and hard instances, following the structure and format of the datasets provided in the original runner repository.

---

## 1. Problem Description

The 0-1 Knapsack Problem is defined as follows:

Given
- a capacity C
- n items, each with weight w[i] and value v[i]

pick a subset of items so that
- the total weight does not exceed C
- the total value is maximized
- each item can be taken at most once (0-1 constraint)

This is a classic NP-hard combinatorial optimization problem, but the DP approach solves it in pseudo-polynomial time.

---

## 2. Dynamic Programming Approach

Define a DP table of size (n+1) x (C+1):

DP[i][j] = maximum total value achievable using the first i items with capacity j.

Transition:

If weight of item i is greater than j  
DP[i][j] = DP[i-1][j]

Else  
DP[i][j] = max( DP[i-1][j], value[i] + DP[i-1][j - weight[i]] )

The final answer is DP[n][C].

To recover the selected items, backtrack from DP[n][C].

---

## 3. Pseudocode

```
function knapsack(values, weights, C):
n = number of items
let DP be array (n+1) x (C+1)
for i from 0 to n:
    for j from 0 to C:
        if i == 0 or j == 0:
            DP[i][j] = 0
        else if weights[i-1] <= j:
            DP[i][j] = max(
                DP[i-1][j],
                values[i-1] + DP[i-1][j - weights[i-1]]
            )
        else:
            DP[i][j] = DP[i-1][j]

selectedItems = empty list
j = C

for i from n down to 1:
    if DP[i][j] != DP[i-1][j]:
        add item (i-1) to selectedItems
        j = j - weights[i-1]

return DP[n][C], selectedItems

```


---

## 4. Project Structure

```
src/
    main/
    java/
        InstanceReader.java
        KnapsackSolver.java
        Main.java
    resources/
        knapsack
            all instances .json
        

```


The solver reads each JSON instance from the resources folder, runs the DP algorithm, and prints the detailed result.

---

## 5. Running Experiments

All instance files are stored under:
```
resources/knapsack/ 
```

Inside this folder you will find:

- Multiple instance JSON files (both easy and hard)
- `index.json` (lists all instances and their difficulty level)
- `solutions.json` (contains the optimal value for each instance)

The program reads **index.json**, which indicates:

- instance name
- difficulty (easy or hard)
- file name

Example entry from `index.json`:

``` 
{
"instance_name": "f3_l-d_kp_4_20",
"file": "f3_l-d_kp_4_20.json",
"difficulty": ["easy"]
}
```
The solver uses this index to determine which files to load.


When running the program, the user is prompted:

Select what you want to run:
- 1 - Easy instances
- 2 - Hard instances
- 3 - All instances
Option:


The program then:

1. Loads the instances corresponding to the selected group
2. Solves each one using the DP algorithm
3. Loads the optimal value from solutions.json
4. Compares results
5. Prints correctness and timings
6. At the end, prints the total execution time for all evaluations

---

## 6. Example Output

Below is an example of output for an easy instance:

``` 
====================================
Instance: f3_l-d_kp_4_20
Difficulty: ["easy"]
Total Value (your result): 35
Optimal Value: 35
Total Weight: 18
Selected Items: [3, 1, 0]
Runtime: 0 ms
Status: CORRECT
```


Example for a hard instance:

```
====================================
Instance: knapPI_1_500_1000_1
Difficulty: ["hard"]
Total Value (your result): 28857
Optimal Value: 28857
Total Weight: 2543
Selected Items: [494, 493, 480, 476, ...]
Runtime: 7 ms
Status: CORRECT
```

At the end:
```
Total execution time: 1845 ms
```

---

## 7. Example Instance Format

The project supports both formats seen in the benchmark repository:

### Simple format (example_knapsack_01.json)
```
{
"capacity": 5,
"item_values": [3, 4, 5, 6],
"item_weights": [2, 3, 4, 5]
}
```

### Benchmark format
```
{
"dataset_name": "knapsack",
"instance_name": "f3_l-d_kp_4_20",
"item_count": 4,
"capacity": 20,
"item_values": [9, 11, 13, 15],
"item_weights": [6, 5, 9, 7]
}
```

---

## 8. Notes on Performance

The dynamic programming implementation is efficient enough to correctly solve:

- all easy instances
- all hard instances, including those with up to 10,000 items

Execution times remain low due to using an iterative bottom-up DP table and optimized backtracking.

---

## 9. Usage

Build with Maven, then run:
```
mvn clean package
java -cp target/classes:target/dependency/* Main
```
