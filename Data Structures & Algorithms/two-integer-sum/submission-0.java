class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int r=target-nums[i];
            if(m.containsKey(r)){
                return new int[]{m.get(r),i};
            }
            if(!m.containsKey(nums[i]))
                m.put(nums[i],i);
        }
        return new int[]{};
    }
}
