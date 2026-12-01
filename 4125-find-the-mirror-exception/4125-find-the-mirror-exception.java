class Solution {
    public int find(int n){
        int rev =0;
        while(n>0){
            rev = rev*10+n%10;
            n = n/10;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        for(int i=0; i<n ; i++){
            int ans = find(nums[i]);
            boolean flag = false;
            for(int j=0; j<n ; j++){
                if(nums[j]==ans){
                    flag = true;
                    break;
                }
            }
            if(!flag) return nums[i];
        }
        return -1;
    }
}