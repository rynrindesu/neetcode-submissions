class Solution {
    public boolean hasDuplicate(int[] nums) {

        if (nums == null || nums.length == 0) {
            return false;
        }

        Set<Integer>seen = new HashSet<>();
        for (int i = 0; i < nums.length; i++) { // Repeated n-times

            if (seen.contains(nums[i])) {   // O(1) look-up
                return true;
            } 

            seen.add(nums[i]);  // O(1) adding
        }

        return false;
    }
}