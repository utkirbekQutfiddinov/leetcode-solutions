class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left=0, right=0;
        int sum=0;
        int res=-1;

        while(true){
            if(sum<target){
                if(right==nums.length) break;
                sum+=nums[right];
                right++;
            }else{
                if(res==-1){
                    res=right-left;
                }else{
                    res=Math.min(res,right-left);
                }
                sum-=nums[left];
                left++;
            }
        }

        return res==-1?0:res;
    }
}