class Solution {
    public int majorityElement(int[] nums) {
          int count=0;
        int current=0;
        int candidate=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            current=nums[i];
            if(count==0){
                candidate=current;
                count++;
            }
            else if(current!=candidate){
                count--;
            }else if(current==candidate){
                count++;
            }

        }
        return candidate;
    }
}