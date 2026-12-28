class Solution {
    public boolean isPossibleToSplit(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int len = nums.length;
        for(int i=0; i<len; i++){
            int count = map.getOrDefault(nums[i], 0) + 1;
            map.put(nums[i], count);
        }
        for(int i = 0; i< len; i++){
            if(map.get(nums[i])>2){
                return false;
            }
        }
        return true;
    }
}