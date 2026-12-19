class Solution {
    public boolean checkValidString(String s) {
        int minOpen = 0;
        int maxOpen = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '*') {
                minOpen = Math.max(0, minOpen - 1);
                maxOpen++;
            } else if (s.charAt(i) == '(') {
                minOpen++;
                maxOpen++;
            } else {
                minOpen = Math.max(0, minOpen - 1);
                maxOpen--;

                if (maxOpen < 0)
                    return false;
            }
        }

        return minOpen == 0;
    }
}
