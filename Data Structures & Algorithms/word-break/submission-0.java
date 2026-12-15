class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>();

        for (String word : wordDict) {
            words.add(word);
        }
        Boolean[] memo = new Boolean[s.length()];
        return canBreak(0, s, memo, words);
    }

    public boolean canBreak(int start, String s, Boolean[] memo, Set<String> words) {
        if (start == s.length())
            return true;

        if (memo[start] != null)
            return memo[start];

        for (int end = start + 1; end <= s.length(); end++) {
            String candidate = s.substring(start, end);
            if (words.contains(candidate) && canBreak(end, s, memo, words)) {
                memo[start] = true;
                return true;
            }
        }

        memo[start] = false;
        return false;
    }
}
