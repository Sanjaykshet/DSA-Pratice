class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> innerlist = new ArrayList<>();
        int len = candidates.length;
        function(candidates,len,0,innerlist,list,target,0);
        return list;
    }
    public void function(int[] nums,int len,int index,List<Integer> inner,List<List<Integer>> l,int target,int sum){
        if(index == len){
            if(sum == target){
                l.add(new ArrayList<>(inner));
            }
            return;
        }

        function(nums,len,index+1,inner,l,target,sum);
        if(sum+nums[index] <= target){
            inner.add(nums[index]);
            function(nums,len,index,inner,l,target,sum+nums[index]);
            inner.remove(inner.size()-1);
        }
        return;
    }
}