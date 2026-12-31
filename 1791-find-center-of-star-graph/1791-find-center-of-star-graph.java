class Solution {
    public int findCenter(int[][] A) {
        return A[0][0] == A[1][0] || A[0][0] == A[1][1] ? A[0][0] : A[0][1];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna