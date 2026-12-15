class Solution {
    public int subarrayBitwiseORs(int[] arr) {
        Set<Integer> prev = new HashSet<>();
        Set<Integer> result = new HashSet<>();
        Set<Integer> currn = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            for (int num : prev) {
                currn.add(arr[i] | num);
                result.add(arr[i] | num);
            }

            currn.add(arr[i]);
            result.add(arr[i]);
            prev = new HashSet<>(currn);
            currn.clear();
        }
        return result.size();

    }
}