class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);

        Deque<String> queue = new ArrayDeque<>();

        if(!dict.contains(endWord)) return 0;
        dict.remove(beginWord);
        queue.offer(beginWord);

        int level = 1;
        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i = 0; i < size; i++){
                String candidate = queue.poll();
                if(candidate.equals(endWord)) return level;
                char[] curr = candidate.toCharArray();

                for(int j = 0; j < curr.length; j++){
                    char original = curr[j];
                    for(char c = 'a'; c <= 'z'; c++){
                        if(c == original) continue;

                        curr[j]= c;

                        String newCurr = String.valueOf(curr);
                        if(dict.remove(newCurr)){
                            queue.offer(newCurr);
                        }
                    }

                    curr[j] = original;
                }

            }
            level++;
        }
        return 0;
    }
}
