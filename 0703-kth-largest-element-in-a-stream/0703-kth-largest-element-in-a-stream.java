class KthLargest {
    int k;
    PriorityQueue<Integer> minheap;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        minheap = new PriorityQueue<>();

        for(int i=0;i<nums.length;i++){
            if(minheap.size() < k){
                minheap.offer(nums[i]);
            }
            else if( minheap.peek() < nums[i] ){
                minheap.poll();
                minheap.offer(nums[i]);
            }
        }
    }
    
    public int add(int val) {
       
            if(minheap.size() < k){
                minheap.offer(val);
            }
            else if(minheap.peek() < val){
                minheap.poll();
                minheap.offer(val);
            }
        return minheap.peek();

    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */