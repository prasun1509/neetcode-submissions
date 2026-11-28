class Solution {
    public static void main(String[] args){
        
    }
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[2*nums.length];
        for(int i=0;i<2*nums.length;i++){
            ans[i]=nums[i%nums.length];

        }
        return ans;
        
    }
}