class Solution {
    public int lastStoneWeight(int[] stones) {
        if(stones.length == 1){
            return stones[0];
        }
        PriorityQueue<Integer> maxheap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<stones.length;i++){
            maxheap.offer(stones[i]);
        }

        while(maxheap.size() > 1){
            int n1 = maxheap.poll();
            int n2 = maxheap.poll();
            if(n1 == n2){
                continue;
            }else{
                int n = n1-n2;
                maxheap.offer(n);
            }
        }
        if(maxheap.size() == 0){
            return 0;
        }
        return maxheap.peek();
    }
}