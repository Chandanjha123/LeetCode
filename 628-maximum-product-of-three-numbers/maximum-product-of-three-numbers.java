class Solution {
    public int maximumProduct(int[] nums) {
        int n = nums.length;

        if (n == 3)
            return nums[0] * nums[1] * nums[2];

        int maxProduct = 0;
        int maximum = Integer.MIN_VALUE;
        int secondMaximum = Integer.MIN_VALUE;
        int thirdMaximum = Integer.MIN_VALUE;
        int minimum = Integer.MAX_VALUE;
        int secondMinimum = Integer.MAX_VALUE;

        for (int num : nums) {

            if (num >= maximum) {
                thirdMaximum = secondMaximum;
                secondMaximum = maximum;
                maximum = num;
            } else if (num > secondMaximum) {
                thirdMaximum = secondMaximum;
                secondMaximum = num;
            } else if (num > thirdMaximum) {
                thirdMaximum = num;
            }

            if (num < minimum) {
                secondMinimum = minimum;
                minimum = num;
            } else if (num < secondMinimum) {
                secondMinimum = num;
            }
        }
        int postitveMax = maximum * secondMaximum * thirdMaximum;
        int negativeMax = minimum * secondMinimum * maximum;
        maxProduct = Math.max(postitveMax, negativeMax);

        return maxProduct;
    }
}