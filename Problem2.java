class Problem2 {

    int count = 0;

    public int countArrangement(int n) {
        count = 0;
        boolean[] arr = new boolean[n + 1];
        helper(n, 1, arr);
        return count;
    }

    private void helper(int n, int index, boolean[] arr) {

        // Base case
        if (index == n + 1) {
            count++;
            return;
        }

        // Backtracking logic
        for (int i = 1; i <= n; i++) {

            if (arr[i] == true) continue;

            if (i % index == 0 || index % i == 0) {

                arr[i] = true;

                helper(n, index + 1, arr);

                arr[i] = false;
            }
        }
    }

    public static void main(String[] args) {

        Problem2 obj = new Problem2();

        int n = 4;
        int result = obj.countArrangement(n);

        System.out.println(result);
    }
}

/*
Time Complexity  : O(n * n!) - Upper bound
Space Complexity : O(n)
*/