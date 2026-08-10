class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> seenbefore = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            int currentnum = nums[i];

            if(seenbefore.add(currentnum)== false){
                return true;
            }
        }
        return false;
    }
} // This is the optimal solution
// Basically create an empty bucket jise fill krenge with different numbers, duplicates wale reject krenge