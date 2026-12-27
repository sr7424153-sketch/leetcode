class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int mindiff=Integer.MAX_VALUE;
        Arrays.sort(nums);
        int min_sum=0;
        int diff=0;
        for(int i=0;i<nums.length-2;i++){
           int  left=i+1;
           int  right=nums.length-1;
           while(left<right){
            int sum=nums[i]+nums[left]+nums[right];
            diff=Math.abs(sum-target);

            if(mindiff>diff){
                mindiff=diff;
                min_sum=sum;
            }
            if(sum==target){
                left++;
                right--;
                return sum;
            }
            else if(sum<target){
                left++;
            }
            else{
                right--;
            }
           }
                   }
                   return min_sum;
        
        
    }
}