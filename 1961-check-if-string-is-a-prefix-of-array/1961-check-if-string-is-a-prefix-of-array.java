class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for (String word : words) {
            if (!s.startsWith(word, i))
                return false;
            i += word.length();
            if (i == s.length())
                return true;
        }

        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna