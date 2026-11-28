class Solution {
    public boolean hasDuplicate(int[] nums) {
        // HashSet<Integer> set = new HashSet();
        // for(int i =0;i<nums.length;i++){
        //     set.add(nums[i]);
        // }
        // if(set.size()==nums.length){
        //      return false;//no duplicate
        // }
     
        // return true;

        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        for(int key:map.keySet()){
            if(map.get(key)>1)
            return true;
        }
        return false;
        
    }
}