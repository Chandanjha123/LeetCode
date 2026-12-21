class Solution {
    public int[] replaceElements(int[] arr) {
        int[] newArr = arr.clone();
        int n = arr.length;
        int rightMost = n - 1;
        int leftMost = n - 2;

        while (leftMost >= 0) {
            if (newArr[leftMost] <= arr[rightMost]) {
                newArr[leftMost] = arr[rightMost];

            } else {
                newArr[leftMost] = arr[rightMost];
                rightMost = leftMost;
            }
            leftMost--;
        }
        newArr[n - 1] = -1;
        return newArr;

    }
}