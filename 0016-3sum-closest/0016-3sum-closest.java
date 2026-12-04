class Solution {
    public int threeSumClosest(int[] nums, int target) {
       int closest = nums[0] + nums[1] + nums[2];
      Arrays.sort(nums);
      for(int i=0;i<nums.length-2;i++)
      {
        if(i!=0 && nums[i]==nums[i-1])
        {
              continue;
        }
        int left=i+1;
        int right=nums.length-1;
        while(left<right)
        {
            if(nums[i]+nums[left]+nums[right]==target)
            {
                right--;
                left++;
                return target;
            }
            else if(nums[i]+nums[left]+nums[right]>target)
            {
                int sum=nums[i]+nums[left]+nums[right];
                if(Math.abs(target - sum)<Math.abs(target - closest))
                {
                    closest=sum;
                } 
                right--;
            }
            else
            {
                int sum=nums[i]+nums[left]+nums[right];
                if(Math.abs(target - sum)<Math.abs(target - closest))
                {
                    closest=sum;
                }                
                left++;
            }
        }
      }
      return closest;
    }
}