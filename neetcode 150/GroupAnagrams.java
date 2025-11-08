class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> numHashSet = new HashSet<>();

        for(int i=0; i< nums.length; i++) {
            if(!numHashSet.contains(nums[i])) {
                numHashSet.add(nums[i]);
            } else {
                return true;
            }
        }
        return false;
    }
}