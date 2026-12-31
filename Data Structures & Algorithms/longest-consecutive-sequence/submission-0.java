class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int longStreak = 0;
        int currentStreak;
        for(int num : nums){
            set.add(num);
        }
        for(int num : set){
            if(!set.contains(num - 1)){
                currentStreak = 1;
                while(set.contains(num + 1)){
                    num++;
                    currentStreak++;
                }
                longStreak = Math.max(longStreak,currentStreak);
            }
        }
        return longStreak;
    }
}
