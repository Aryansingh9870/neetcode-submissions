class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int longest = 0;
            for(int num : set){
                if(!set.contains(num - 1)){
                    int currentNum = num;
                    int count = 0;
                    while(set.contains(currentNum)){
                        currentNum++;
                        count++;
                    }
                    longest = Math.max(longest, count);
                }
            }
        
        return longest;
    }
}
