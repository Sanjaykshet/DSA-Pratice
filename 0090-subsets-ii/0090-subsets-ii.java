class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet<>();
        List<Integer> list = new ArrayList<>();

        function(nums,0,list,result);
        return new ArrayList<>(result);
    }
    public void function(int[] nums,int index,List<Integer> list,Set<List<Integer>> result){
        if(nums.length == index){
            result.add(new ArrayList<>(list));
            return;
        }
        function(nums,index+1,list,result);
        list.add(nums[index]);
        function(nums,index+1,list,result);
        list.remove(list.size()-1);
        return;
    }
}