class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        // Set<List<Integer>> result = new HashSet<>();
        List<List<Integer>> result  = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        function(nums,0,list,result);
        // return new ArrayList<>(result);
        return result;
    }
   /*  public void function(int[] nums,int index,List<Integer> list,Set<List<Integer>> result){
        if(nums.length == index){
            result.add(new ArrayList<>(list));
            return;
        }
        function(nums,index+1,list,result);
        list.add(nums[index]);
        function(nums,index+1,list,result);
        list.remove(list.size()-1);
        return;
    } */
    public void function(int[] nums,int index,List<Integer> list,List<List<Integer>> result){
        if(nums.length == index){
            result.add(new ArrayList<>(list));
            return;
        }
        //skip 
        int nextindex = index+1;
        while(nextindex<nums.length && nums[index] == nums[nextindex]){
            nextindex++;
        }
        function(nums,nextindex,list,result);
        //pick and move to next index
        list.add(nums[index]);
        function(nums,index+1,list,result);
        list.remove(list.size()-1);
        return;
    }
}