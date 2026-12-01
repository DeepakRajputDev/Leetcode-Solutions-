class Solution {
    public int lower(int[] nums){
        int n = nums.length;
        int low =0;
        int high = n-1;
        while(low<=high){
            int mid = low +(high-low)/2;
            if(nums[mid]>0){
                high = mid-1;
            }
            else low = mid+1;
        }
        return low;
    }
     public int upper(int[] nums){
        int n = nums.length;
        int low =0;
        int high = n-1;
        while(low<=high){
            int mid = low +(high-low)/2;
            if(nums[mid]<0){
                low = mid+1;
            }
            else high = mid-1;
        }
        return low;
    }
    public int maximumCount(int[] nums) {
        int n = nums.length;
        int pos = lower(nums);
        int neg = upper(nums);
        return Math.max(neg,n-pos);
    }
}