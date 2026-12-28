#Problem 1

# This code uses backtracking (DFS with in-place swapping) to generate valid permutations of 1 through n one position at a time, pruning invalid branches early.
# Think of pivot as the current 1-based slot (pos = pivot + 1) you are filling. Indices before pivot are already locked in; indices from pivot to the end hold remaining unused numbers. 
# Swapping n_list[i] into pivot tries each remaining candidate in that slot.
# Right after placing a number at pivot, it checks the divisibility rule (val % pos == 0 or pos % val == 0). 
# If it fails, it skips recursing deeper down that branch—avoiding dead-end permutations.
# After recursing to pivot + 1, it swaps back to restore n_list for the next candidate. When pivot reaches n, all slots are validly filled, so count increments by 1.


#T: O(k), where k is the number of valid permutations explored.
#S: O(n)

class Solution:
    def countArrangement(self, n: int) -> int:
        n_list = [i+1 for i in range(n)]
        count = 0

        def dfs(n_list, pivot):
            nonlocal count
            if pivot == len(n_list):
                count += 1
                return

            for i in range(pivot, len(n_list)):
                n_list[i], n_list[pivot] = n_list[pivot], n_list[i]
                if (n_list[pivot] % (pivot+1) == 0 or (pivot+1) % n_list[pivot] == 0):
                    dfs(n_list, pivot+1)

                n_list[i], n_list[pivot] = n_list[pivot], n_list[i]

        dfs(n_list, 0)
        return count