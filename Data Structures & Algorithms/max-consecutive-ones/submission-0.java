class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int countOnes = 0;
        int ones = 1;
        int max = 0;

        for(int i=  0 ; i<nums.length ; i++){
            if(nums[i] == ones){
                countOnes++;
                if(countOnes > max){
                    max = countOnes;
                }
            } else {
                countOnes = 0;
            }
        }

        return max;
    }
}