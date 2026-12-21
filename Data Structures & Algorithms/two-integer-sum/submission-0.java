class Solution {
    public int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return null;
        }
        
        Map<Integer, Integer> seen = new HashMap<>();
        int[] result = new int[2];
        for (int i = 0; i < nums.length; i++) {
            int difference = target - nums[i];
            if (seen.containsKey(difference)) {
                result[0] = seen.get(difference);
                result[1] = i;
                break;
            } else {
                seen.put(nums[i], i);
            }
        }

        return result;

    }
}
