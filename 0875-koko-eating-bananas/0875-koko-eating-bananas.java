class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low=1; int high=Arrays.stream(piles).max().getAsInt();
        int ans=0;

        while(low<=high){
            int mid=low+(high-low)/2;
            long totalh=calcHours(piles,mid);
            if(totalh<=h){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return ans;

        
    }

    private long calcHours(int[] arr,int mid){
        long totaltime=0;

        for(int i=0;i<arr.length;i++){
            totaltime+=(arr[i]+mid-1)/mid;
        }

        return totaltime;
    }
}