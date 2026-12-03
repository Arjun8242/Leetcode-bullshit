class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int n=nums.length;
        int max=Integer.MIN_VALUE;
        for(int x:nums){
            max=Math.max(x, max);
        }

        int low=1;
        int high=max;
        int ans=-1;

        while(low<=high){
            int mid=(low+high)/2;

            if(possible(nums, threshold, mid)){
                high=mid-1;
                ans=mid;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }

    //took from koko banana
    public boolean possible(int[] piles, int h, int x){
        int hours=0;

        for(int p:piles){
            hours+=(int)Math.ceil((double)p/x);
        }
        
        return hours<=h;
    }
}