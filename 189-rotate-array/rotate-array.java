class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n == 1)
            return;
        if (n == k)
            return;
        int rotate = 0;
        if (k > n) {
            rotate = k % n;
        } else {
            rotate = k;
        }
        reverse(nums, 0, n - 1);
        reverse(nums, 0, rotate - 1);
        reverse(nums, rotate, n - 1);
    }

    public void reverse(int[] nums, int first, int last) {
        while (first < last && last != first) {
            int temp = nums[first];
            nums[first] = nums[last];
            nums[last] = temp;
            first++;
            last--;
        }

    }
}