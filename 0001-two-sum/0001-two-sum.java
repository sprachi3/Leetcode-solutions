class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        ArrayList<Integer> arr=new ArrayList<>();

        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==target){
                    arr.add(i);
                    arr.add(j);
                }
            }
        }

        int[] res={arr.get(0),arr.get(1)};
        return res;
        
    }
}