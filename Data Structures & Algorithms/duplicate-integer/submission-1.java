class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> seenbefore = new HashSet<>();
        for(int i=0; i<nums.length; i++) {
            int current = nums[i];
            if(seenbefore.add(current)==false){
                return true;
            }
        }
        return false;
    }
}