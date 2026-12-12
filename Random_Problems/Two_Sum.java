class Solution { //Brute Force - TC- O(n^2)                                                  
    public int[] twoSum(int[] nums, int target) {
        int a[] = new int[2];
        for(int i =0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    a[0]=i;        //OR return new int[]{i,j};
                    a[1]=j;
                    continue;
                }
            }
        }
        return a;                  //return new int[]{}; Same result with less line of code
    }
}
