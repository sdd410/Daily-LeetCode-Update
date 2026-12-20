# Repository Fix Report

## Summary
All 20 Java files across the repository and the IntelliJ module configuration were audited, fixed, compiled, and verified. Every Java file now compiles cleanly standalone with `javac -Xlint:all` (0 errors, 0 warnings), all 3 `wise-round` harnesses pass 10/10 tests (including the `n = 200,000` performance benchmark), and all 17 LeetCode solutions pass functional and edge-case tests.

## Changes Made

### `wise-round/`
- **`wise-round/OptimizingResourceUtilization.java`**: Replaced the O(n²) linear scan over `ArrayList<Integer>` with an O(n log n) non-mutating two-pointer sweep line over sorted cloned `start` and `end` arrays, preserving inclusive overlap semantics (`starts[i] <= ends[j]`). Removed the stale `// TODO: your solution here` comment. Performance for `n = 200,000` improved from `7186 ms` (`TOO SLOW`) to `227 ms` (`OK`).
- **`wise-round/CurrencyConverter.java`**: Hardened rate validation to reject non-finite values (`!Double.isFinite(r.rate()) || r.rate() <= 0`), preventing `NaN` or `Infinity` from bypassing `<= 0`.
- **`wise-round/OddOneOut.java`**: Audited and verified passing 10/10 tests with no changes required.

### `amazon-prep/`
- **`amazon-prep/56. mergeIntervals.java`**: Added `import java.util.Arrays;` and null/empty guard returning `new int[0][]`.
- **`amazon-prep/200. findIsland.java`**: Added null/empty grid guard returning `0`.
- **`amazon-prep/347. TopKFrequencies.java`**: Added `HashMap`, `Map`, and `PriorityQueue` imports; added null/empty/`k <= 0` guard; bounded output length with `Math.min(k, priorityOrder.size())` to avoid unboxing `null` if `k` exceeds unique element count.
- **`amazon-prep/399. EvaluateDivision.java`**: Added `ArrayList`, `HashMap`, `HashSet`, `List`, `Map`, and `Set` imports (fixed 17 compilation errors); made inner `Node` class `static`.
- **`amazon-prep/695. findMaxIslandSize.java`**: Added null/empty grid guard returning `0`.

### LeetCode Series (`10-series/`, `100-series/`, `500-series/`, `700-series/`, `800-series/`)
- **`10-series/81. SearchRotatedSortedArray.java`**: Added null/empty array guard returning `false`.
- **`10-series/83. DeletingDuplicateLinkedList.java`**: Added top-level `ListNode` definition for standalone compilation.
- **`100-series/102. BinaryTreeLevelOrderTraversal.java`**: Added explicit `java.util` imports, top-level `TreeNode` definition, and replaced parameter mutation of `root` with local variable `node`.
- **`100-series/102. BinaryTreeLevelOrderTraversalWithRecursion.java`**: Added explicit `java.util` imports, top-level `TreeNode` definition, changed boxed `Integer level` to primitive `int level`, and renamed misleading `bfs` helper to `dfs`.
- **`100-series/104. MaximumDepthOfBinaryTree.java`**: Added top-level `TreeNode` definition for standalone compilation.
- **`100-series/141. LinkedListCycle.java`**: Changed `public class Solution` to `class Solution` (matching filename rules), added top-level `ListNode` definition, and introduced local `slow` pointer instead of mutating `head`.
- **`100-series/142. LinkedlistCycleEntryPoint.java`**: Changed `public class Solution` to `class Solution`, added `ArrayList`/`List` imports, added top-level `ListNode` definition, and avoided mutating `head` in `detectCycleWithList`.
- **`100-series/153. FindMinFromRotatedSortedArray.java`**: Audited, compiled cleanly, and passed tests with no changes required.
- **`500-series/543. DiameterOfBinaryTree.java`**: Reset `diameter = 0;` at the start of `diameterOfBinaryTree` so reusing the same `Solution` instance does not leak stale state across calls; added top-level `TreeNode` definition.
- **`700-series/704. BinarySearch.java`**: Audited, compiled cleanly, and passed tests with no changes required (preserved commented recursive implementation).
- **`700-series/707. LinkedListImplementation.java`**: Fixed `addAtIndex` to ignore negative indices (`if (index < 0 || index > size) return;`) instead of erroneously inserting at index 1.
- **`800-series/876. MiddleOfTheLisnkedList.java`**: Added null-head guard, removed unused `boolean flag = false;`, used local `slow` pointer instead of mutating `head`, simplified loop condition, and added top-level `ListNode` definition.

### Configuration & Build Output
- **`.idea/Daily-LeetCode-Update.iml`**: Fixed broken `$MODULE_DIR$`-relative source folder paths (`.idea/` is `$MODULE_DIR$`, not the repo root) and removed nonexistent `custom-problems` and `.idea` source folder entries, leaving only `file://$MODULE_DIR$/../wise-round`.
- **`out/production/Daily-LeetCode-Update/`**: Recompiled `wise-round/*.java` so existing build output matches updated source files.

## Technical Decisions
- **Standalone compilation vs. LeetCode copy-paste compatibility**: Added `ListNode` and `TreeNode` as top-level package-private classes outside `class Solution` (matching `707. LinkedListImplementation.java` and LeetCode's exact API) rather than nesting them inside `Solution`. This lets every file compile standalone with `javac` while keeping every `class Solution` body directly pasteable into LeetCode.
- **Package-private `class Solution`**: Converted `public class Solution` in `141` and `142` to `class Solution` to match the rest of the repository and satisfy Java's public-class filename rule without renaming files.
- **Preserved filenames and comments**: Kept existing filenames (including `800-series/876. MiddleOfTheLisnkedList.java`, which has a spelling typo in the filename) and existing comments/commented alternatives intact to avoid unnecessary git churn.
- **IntelliJ source root**: Kept only `wise-round` as an IntelliJ source folder because the 16 LeetCode files intentionally share the default-package `class Solution` name and would conflict if compiled together in a single source root.
- **Documentation note**: Kept `detectCycleWithList` using `ArrayList` as named (rather than renaming it or changing it to `HashSet`) to preserve its existing API and intent.

## Verification
1. **Standalone compilation (`javac -Xlint:all`)**: **20 / 20** files compiled with 0 errors and 0 warnings.
2. **`wise-round` harnesses** (`java <file>`):
   - `CurrencyConverter.java`: **10 / 10 passed**
   - `OddOneOut.java`: **10 / 10 passed**
   - `OptimizingResourceUtilization.java`: **10 / 10 passed**, `Perf (n=200000): 227 ms OK` (down from `7186 ms TOO SLOW`)
3. **LeetCode functional & edge-case tests** (isolated compilation + `-ea` assertions covering examples, null/empty inputs, state reuse in `543`, negative index in `707`, self-cycles in `141`/`142`, and `k > unique` in `347`): **17 / 17 passed**.
4. **Extra `wise-round` edge-case checks**:
   - `CurrencyConverter`: rejected `NaN`, `+Infinity`, `-Infinity`, `0.0`, and `-1.5`; verified multi-hop cycle consistency (**6 / 6 passed**).
   - `OptimizingResourceUtilization`: verified non-mutation of input arrays, empty input (`0`), and identical single-point intervals (`3`) (**passed**).
5. **Build output refresh**: `javac -d out/production/Daily-LeetCode-Update wise-round/*.java` exited 0.


---

## DS & Algorithm Package Restructuring

### Summary
Reorganized all 20 Java solutions from number/prep folders (`10-series/`, `100-series/`, `500-series/`, `700-series/`, `800-series/`, `amazon-prep/`, `wise-round/`) into proper Java packages under `src/` grouped by primary data structure / algorithm, with shared node classes in `src/common/`.

### Decisions
- **Source root (`src/`)**: Adopted standard Java/IntelliJ `src/` layout and updated `.idea/Daily-LeetCode-Update.iml` to point solely to `file://$MODULE_DIR$/../src`.
- **Shared definitions (`common`)**: Extracted `common.ListNode` and `common.TreeNode` with `public` fields and constructors so linked list and tree packages no longer duplicate node definitions.
- **Unique public classes**: Replaced duplicate default-package `class Solution` declarations with descriptive `public class` names matching each filename (e.g., `binarysearch.SearchRotatedSortedArrayII`, `graphs.EvaluateDivision`, `linkedlist.MiddleOfTheLinkedList` — fixing the prior `LisnkedList` filename typo).
- **Package mapping**:
  - `binarysearch`: LC 81, LC 153, LC 704
  - `linkedlist`: LC 83, LC 141, LC 142, LC 707, LC 876
  - `trees`: LC 102 (iterative & recursive), LC 104, LC 543
  - `graphs`: LC 200, LC 695, LC 399, `CurrencyConverter`
  - `heap`: LC 347
  - `intervals`: LC 56, `OptimizingResourceUtilization`
  - `hashing`: `OddOneOut`
- **Documentation**: Updated `Run:` commands inside the 3 interview classes and documented the full package structure and build commands in `README.md`.

### Verification
1. **Unified compilation (`javac -Xlint:all`)**: **22 / 22** files under `src/` compiled together into `out/production/Daily-LeetCode-Update` with 0 errors and 0 warnings.
2. **Standalone `main()` harnesses**:
   - `graphs.CurrencyConverter`: **10 / 10 passed**
   - `hashing.OddOneOut`: **10 / 10 passed**
   - `intervals.OptimizingResourceUtilization`: **10 / 10 passed**, `Perf (n=200000): 46 ms OK`
3. **Packaged DSA suite (`VerifyPackagedAll`)**: **17 / 17** classes passed with `-ea` assertions against `out/production/Daily-LeetCode-Update`.
