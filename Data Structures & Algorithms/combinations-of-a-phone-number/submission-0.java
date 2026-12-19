class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> dict = List.of("", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz");
        List<String> ans = new ArrayList<>();
        if (digits.isEmpty()) return ans;
        backtrack(digits, dict, 0, ans, new StringBuilder());

        return ans;
    }

    public void backtrack(
        String digits, List<String> dict, int start, List<String> ans, StringBuilder sb) {
        if (start == digits.length()) {
            ans.add(sb.toString());
            return;
        }
        String curr = dict.get(digits.charAt(start) - '0');
        for (int i = 0; i < curr.length(); i++) {
            sb.append(curr.charAt(i));
            backtrack(digits, dict, start + 1, ans, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
