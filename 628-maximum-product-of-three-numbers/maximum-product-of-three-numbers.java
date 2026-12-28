class Solution {
    public int maximumProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int maxProduct = 0;
        int maximum = nums[n - 1];
        int secondMaximum = nums[n - 2];
        int thirdMaximum = nums[n - 3];
        int minimum = nums[0];
        int secondMinimum = nums[1];

        int positiveMax = maximum * secondMaximum * thirdMaximum;
        int negativeMax = minimum * secondMinimum * maximum;
        maxProduct = Math.max(positiveMax, negativeMax);
        return maxProduct;
    }
}