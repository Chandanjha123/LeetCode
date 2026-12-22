class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int firstPointer = m - 1;
        int secondPointer = n - 1;
        int value = m + n - 1;

        while (firstPointer >= 0 && secondPointer >= 0) {
            if (nums1[firstPointer] <= nums2[secondPointer]) {
                nums1[value] = nums2[secondPointer];
                secondPointer--;
                value--;
            } else if (nums1[firstPointer] > nums2[secondPointer]) {
                nums1[value] = nums1[firstPointer];
                value--;
                firstPointer--;
            }
        }
        while (secondPointer >= 0) {
            firstPointer = secondPointer;
            nums1[firstPointer] = nums2[secondPointer];
            secondPointer--;
        }
    }
}