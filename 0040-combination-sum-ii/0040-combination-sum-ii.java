class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> inner = new ArrayList<>();
        function(candidates,0,0,target,inner,list);
        return list;
    }

    /* public void function(int[] nums,int index,int sum,int target,List<Integer> inner,List<List<Integer>> list){
        if(sum == target){
                list.add(new ArrayList<>(inner));
                return;
            }
        if(nums.length == index){
            
            return;
        }

        //skip

        for(int i=index;i<nums.length;i++){
            if(i > index && nums[i] == nums[i-1]){
                continue;
                // skip the duplicates values
            }
            if(sum+nums[i] <= target){
                inner.add(nums[i]);
                function(nums,i+1,sum+nums[i],target,inner,list);
                inner.remove(inner.size()-1);
            }
        }
        return;
        
    } */

    public void function(int[] nums,int index,int sum,int target,List<Integer> list,List<List<Integer>> result){
        if(nums.length == index){
            if(sum == target){
                result.add(new ArrayList<>(list));
            }
                return;
        }

        int nextindex = index+1;
        // skip all occurences of string
        while(nextindex < nums.length && nums[index] == nums[nextindex]){
            nextindex++;
        }
        function(nums,nextindex,sum,target,list,result);

        if(sum+nums[index]<= target){
            list.add(nums[index]);
            function(nums,index+1,sum+nums[index],target,list,result);
            list.remove(list.size()-1);
        }
        return;
        }
    }

