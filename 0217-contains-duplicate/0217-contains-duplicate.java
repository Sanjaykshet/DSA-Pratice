class Solution {
    public boolean containsDuplicate(int[] nums) {
        /* Arrays.sort(nums);

        for(int i=0;i<nums.length;i++){
            if(i < nums.length-1 && nums[i] == nums[i+1]){
                return true;
            }
        }
        return false; */


        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            // map.put(nums[i],map.getOrDefault(nums[i],0)+1);

            if(map.containsKey(nums[i])){
                return true;
            }

            map.put(nums[i],1);
        }
        return false;
    }
}