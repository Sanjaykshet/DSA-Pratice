class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> innerList = new ArrayList<>();
        int len = nums.length;
        function(nums,len,0,innerList,list);
        return list;
    }
    public void function(int[] nums,int len,int index,List<Integer> i,List<List<Integer>> l){
        
        if(index == len){
            l.add(new ArrayList<>(i));
            return;
        }
        function(nums,len,index+1,i,l);
        i.add(nums[index]);
        function(nums,len,index+1,i,l);
        i.remove(i.size()-1);
        return;
    }
}