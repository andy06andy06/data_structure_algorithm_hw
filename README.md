
# Data Structure and Algorithms Coursework

This repository contains a collection of programming assignments from the Data Structure and Algorithms course, implemented in **Java**. The curriculum spans foundational concepts like Union-Find, Stacks, and Queues, to advanced topics including Convex Hull computation, Minimum Spanning Trees (MST), and Shortest Path algorithms.

The project integrates the Princeton University **algs4** library and features an automated unit-testing mechanism using JSON-formatted test cases.

## 🚀 Coursework Overview

### HW1: BoardGame (Union-Find)

* **Topic**: Connected Components.
* **Functionality**: Simulates stone placement in a board game.
* **Key Implementation**: Utilizes `WeightedQuickUnionUF` to determine if a group of stones is "surrounded" and to count the number of independent connected regions on the board.

### HW2: Percolation (System Percolation Model)

* **Topic**: Dynamic Connectivity.
* **Functionality**: Models system percolation within an  grid.
* **Key Implementation**: Determines if a system percolates (top-to-bottom connectivity) and identifies the specific "Percolated Region." Includes optimizations to handle the "Backwash" problem.

### HW3: Warriors (Stack Applications)

* **Topic**: Monotonic Stack.
* **Functionality**: Calculates the influence range (left and right boundaries) for a group of warriors based on their strength and attack range.
* **Key Implementation**: Uses a stack-based approach to achieve linear  time complexity.

### HW4: Airport (Convex Hull)

* **Topic**: Computational Geometry.
* **Functionality**: Given a set of house coordinates, finds the optimal straight line (airport runway) that minimizes the average distance from all houses to that line.
* **Key Implementation**: Implements the **Graham Scan** algorithm to build a convex hull and identifies the optimal axis based on hull edges.

### HW5-1: Kings (Sorting & Comparison)

* **Topic**: Efficient Sorting & Priority.
* **Functionality**: Filters "Kings" from a set of warriors based on strength/range criteria and sorts the top  results.
* **Key Implementation**: Implements the `Comparable` interface and utilizes **Merge Sort** for high-performance ranking.

### HW5-2: CovidSimulation (Priority Queue)

* **Topic**: Event-driven Simulation.
* **Functionality**: Simulates virus spread and population movement between cities to identify the most infected city at any given timestamp.
* **Key Implementation**: Uses a **Min-Priority Queue (MinPQ)** to manage time-series events (Outbreaks, Departures, Arrivals).

### HW6: LongJump (Binary Search Tree)

* **Topic**: Dynamic Statistics & BST.
* **Functionality**: Simulates a long jump competition, supporting dynamic player entry and range-sum queries for scores.
* **Key Implementation**: Custom **BST (Binary Search Tree)** implementation with an augmented `size` attribute to optimize rank and range queries.

### HW7: Cluster (Closest Pair of Points)

* **Topic**: Hierarchical Clustering.
* **Functionality**: Groups points on a 2D plane based on proximity.
* **Key Implementation**: Implements a Single-linkage clustering algorithm, iteratively merging the closest pairs of points until the target number of clusters is reached.

### HW8: Budget (Minimum Spanning Tree)

* **Topic**: Graph Theory - MST.
* **Functionality**: Plans the most cost-effective bridge network to connect multiple islands.
* **Key Implementation**: Utilizes **Prim’s Algorithm** (or Kruskal's) to ensure full connectivity with minimum total edge weight.

### HW9: Flood (Shortest Path)

* **Topic**: Graph Theory - SSSP.
* **Functionality**: Simulates a flood outbreak to predict the sequence in which villages are affected and identifies the last village to be flooded.
* **Key Implementation**: Models flood travel time as edge weights and applies **Dijkstra’s Algorithm** to calculate the shortest paths.

---

## 🛠️ Tech Stack & Tools

* **Language**: Java (JDK 18+)
* **External Libraries**:
* `algs4.jar`: Standard algorithm library by Princeton University.
* `json-simple-1.1.1.jar`: Used for parsing unit test data.


* **IDE**: IntelliJ IDEA / VS Code.
* **Testing Framework**: Integrated JSON test scripts to automatically verify program outputs against expected results (AC/WA determination).

---

## 📂 Directory Structure

* `src/`: Contains the source code files (`.java`) for each assignment.
* `.idea/`: Project configuration files for IntelliJ IDEA.
* `*.json`: Data files containing test cases for each specific homework.
* `out/`: Compiled class files (`.class`).

---

## 💻 How to Run Tests

1. Ensure both `algs4.jar` and `json-simple-1.1.1.jar` are included in your project's build path.
2. Locate the `test` class within the specific assignment (often found commented out at the bottom of the source file or in a standalone file).
3. Run the `main` method. The program will automatically read the corresponding `.json` file and output the results:
```text
Case 1: AC
Case 2: AC
Score: 2 / 2

```
