class Solution {
    public int[] productExceptSelf(int[] nums) {

        if (nums == null || nums.length == 0) { return new int[0]; }

        int totalElements = nums.length;

        // Compute the total product before and after each position
        int[] forwardProduct = new int[totalElements];
        int[] backwardProduct = new int[totalElements];

        for (int i = 1; i < totalElements; i++) {
            if (i == 1) {
                forwardProduct[i] = nums[i - 1];
                backwardProduct[totalElements - i - 1] = nums[totalElements - i];
            } else {
                forwardProduct[i] = forwardProduct[i - 1] * nums[i - 1];
                backwardProduct[totalElements - i - 1] = backwardProduct[totalElements - i] * nums[totalElements - i];
            }
        }

        int[] productExceptSelf = new int[totalElements];
        productExceptSelf[0] = backwardProduct[0];
        productExceptSelf[totalElements - 1] = forwardProduct[totalElements - 1];
        
        for (int i = 1; i < totalElements - 1; i++) {
            productExceptSelf[i] = forwardProduct[i] * backwardProduct[i];
        }

        return productExceptSelf;

    }
}  
