class Solution {
    public int secondHighest(String s) {
        boolean seen = false;
        for (char d : "9876543210".toCharArray())
            if (s.indexOf(d) >= 0) {
                if (seen)
                    return d - '0';
                seen = true;
            }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna