class Solution {
    public void sortColors(int[] nums) {
        int low = 0;          // next boundary for 0s
        int mid = 0;          // current element under inspection
        int high = nums.length - 1; // next boundary for 2s

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
                // Do not increment mid yet; inspect the swapped-in element
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}