
class Solution {
    public long subarrayRanges(int[] arr) {
        int n = arr.length;

        long sumMax = 0;
        long sumMin = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        // Sum of subarray minimums
        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || arr[stack.peek()] >= arr[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                long count = (long) (mid - left) * (i - mid);

                sumMin += (long) arr[mid] * count;
            }

            if (i < n) {
                stack.push(i);
            }
        }

        stack.clear();

        // Sum of subarray maximums
        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || arr[stack.peek()] <= arr[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();

                long count = (long) (mid - left) * (i - mid);

                sumMax += (long) arr[mid] * count;
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return sumMax - sumMin;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna