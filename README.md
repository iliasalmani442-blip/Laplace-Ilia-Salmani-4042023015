# Laplace Expansion - Determinant Calculation

## Project Description

This project implements the calculation of the determinant of a square matrix using the **Laplace Expansion (Cofactor Expansion)** method in Java.

The algorithm uses recursion to calculate the determinant by expanding along the first row and constructing smaller matrices (Minor Matrices) at each recursive step.

## Features

- Recursive implementation of Laplace Expansion.
- Support for square matrices of arbitrary dimensions.
- Construction of minor matrices by removing the corresponding row and column.
- Correct application of alternating signs using (-1)^(i+j).
- Base cases for 1×1 and 2×2 matrices.
- Input validation for non-square matrices and invalid inputs.
- Use of `BigInteger` to prevent integer overflow.

## How to Run

Compile the program:

```bash
javac Main.java
```

Run the program:

```bash
java Main
```

Enter the matrix elements row by row, separating elements with spaces.

### Example Input

```text
1 2 3
0 1 4
5 6 0
```

### Example Output

```text
Input Matrix:
1  2  3
0  1  4
5  6  0

Determinant = 1
```

## Complexity Analysis

Let `n` be the dimension of the square matrix.

### Time Complexity

At each recursive step, the algorithm makes `n` recursive calls, each operating on an `(n-1) × (n-1)` matrix.

Constructing all minor matrices at one level requires O(n³) time.

Therefore, the recurrence relation is:

T(n) = nT(n-1) + O(n³)

Solving this recurrence gives:

**Time Complexity: Θ(n!)**

The factorial growth makes this algorithm inefficient for large matrices.

### Space Complexity

The recursion depth is O(n).

However, each recursive call creates a minor matrix. Since these matrices remain in memory along the active recursion path, the total auxiliary space is:

**Space Complexity: Θ(n³)**

## Conclusion

Laplace Expansion is a simple and educational method for understanding recursive algorithms and determinant calculation.

Despite its mathematical simplicity, its factorial time complexity makes it unsuitable for large matrices.

This project demonstrates the relationship between recursive algorithm design and computational complexity analysis.

## Technologies

- Java
- BigInteger
- Recursive Algorithms
- Matrix Operations
