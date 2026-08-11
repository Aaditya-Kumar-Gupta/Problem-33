# Find nPr

## Problem Statement

Given two integers **n** and **r**, find the value of the permutation **nPr**.

Permutation is defined as:

nPr = n! / (n-r)!

You are guaranteed that **0 ≤ r ≤ n** and the result fits in a 64-bit signed integer.

---

## Input Format

A single line containing two space-separated integers:

n r

---

## Output Format

Print the value of **nPr**.

---

## Constraints

- 0 ≤ r ≤ n ≤ 20

---

## Notes

- 0! = 1
- If r = 0, then nPr = 1

---

## Sample Input

5 2

## Sample Output

20

## Explanation

For n = 5 and r = 2:

5P2 = 5! / 3! = 5 × 4 = 20