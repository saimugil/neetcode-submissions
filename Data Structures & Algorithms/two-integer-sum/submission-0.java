class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer, Integer> nm = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            nm.put(nums[i],i);
        }
        for(int j = 0; j<nums.length; j++){
            if(nm.containsKey(target-nums[j]) && nm.get(target-nums[j])!=j){
             return new int[]{j,nm.get(target-nums[j])};
        }
        }
        return new int[]{0,0};
    }
}
