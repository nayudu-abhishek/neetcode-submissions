class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for(int arr : nums){
            hs.add(arr);
        }
        int logc = 0;
        int count = 0;
        for(int i : hs){
            if(!hs.contains(i - 1)){
                 count = 1;
                int next = i + 1;
                while(hs.contains(next)){
                    next++;
                    count++;
                }
            }
            logc = Math.max(count, logc);
        }
        return logc;
    }
}
