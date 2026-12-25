class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        if (nums == null || nums.length == 0 || k == 0) { return new int[0]; }
        
        // Priority queue to store the k most frequent elements 
        Comparator<int[]> frequencyComparator = (a, b) -> Integer.compare(b[0], a[0]);
        PriorityQueue<int[]> kMostFrequentElements = new PriorityQueue<>(k, frequencyComparator);

        // Sort the array and count the frequency of each element in one pass, O(n)
        Arrays.sort(nums);
        
        int mainPointer = 0;
        int numOfElements = nums.length;
        while (mainPointer < numOfElements) {
            int element = nums[mainPointer];
            int elementCount = 0;
            int countPointer = mainPointer;
            while (countPointer < numOfElements && nums[countPointer] == nums[mainPointer]) {
                elementCount++;
                countPointer++;
            }   
            kMostFrequentElements.add(new int[] {elementCount, element});
            mainPointer = countPointer;
        }
        
        // Extract the result from the priority queue 
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            int[] temp = kMostFrequentElements.poll();
            result[i] = temp[1];
        }

        return result;

    }
}
