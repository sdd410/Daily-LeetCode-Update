# Daily-LeetCode-Update

Java DSA and interview-prep solutions organized by **data structure / algorithm** under `src/`.

## Package Structure

| Package | Data Structure / Algorithm | Files |
|---|---|---|
| `src/common/` | Shared data structure definitions | `ListNode.java`, `TreeNode.java` |
| `src/binarysearch/` | Binary Search | `BinarySearch.java` (LC 704), `FindMinInRotatedSortedArray.java` (LC 153), `SearchRotatedSortedArrayII.java` (LC 81) |
| `src/linkedlist/` | Linked List / Two Pointers / Floyd's Cycle | `RemoveDuplicatesFromSortedList.java` (LC 83), `LinkedListCycle.java` (LC 141), `LinkedListCycleII.java` (LC 142), `MyLinkedList.java` (LC 707), `MiddleOfTheLinkedList.java` (LC 876) |
| `src/trees/` | Binary Trees (BFS / DFS / Recursion) | `BinaryTreeLevelOrderTraversal.java` (LC 102, iterative), `BinaryTreeLevelOrderTraversalRecursive.java` (LC 102, recursive), `MaximumDepthOfBinaryTree.java` (LC 104), `DiameterOfBinaryTree.java` (LC 543) |
| `src/graphs/` | Graphs (DFS / BFS / Weighted Paths) | `NumberOfIslands.java` (LC 200), `MaxAreaOfIsland.java` (LC 695), `EvaluateDivision.java` (LC 399), `CurrencyConverter.java` |
| `src/heap/` | Heap (`PriorityQueue`) + Hashing | `TopKFrequentElements.java` (LC 347) |
| `src/intervals/` | Intervals (Sorting / Sweep Line / Greedy) | `MergeIntervals.java` (LC 56), `OptimizingResourceUtilization.java` |
| `src/hashing/` | Hashing (Frequency / Pattern Counting) | `OddOneOut.java` |

## Compile & Run

Compile all packages together:

```bash
javac -d out/production/Daily-LeetCode-Update $(find src -name '*.java')
```

Run standalone test harnesses:

```bash
java -cp out/production/Daily-LeetCode-Update graphs.CurrencyConverter
java -cp out/production/Daily-LeetCode-Update hashing.OddOneOut
java -cp out/production/Daily-LeetCode-Update intervals.OptimizingResourceUtilization
```
