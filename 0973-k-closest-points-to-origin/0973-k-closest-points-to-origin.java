class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Pair> maxheap = new PriorityQueue<>(
            (a,b) ->{
                if(a.distance!=b.distance){
                    return b.distance-a.distance;
                }
                return 0;
            }
        );
        int len = points.length;
        for(int i=0;i<len;i++){
            int x1 = points[i][0];
            int y1 = points[i][1];
            int distance = (x1*x1)+(y1*y1);

            if (maxheap.size() < k){
                Pair p = new Pair( distance,new int[]{x1,y1});
                maxheap.offer(p);
                
            }else if(maxheap.peek().distance > distance){
                maxheap.poll();
                 Pair p = new Pair( distance,new int[]{x1,y1});
                maxheap.offer(p);
                
            }
        }
        int[][] result = new int[k][2];

        int i=0;
        while(!maxheap.isEmpty()){
            Pair p = maxheap.poll();

            result[i][0] = p.array[0];
            result[i][1] = p.array[1];
            i++;
        }
        return result;
    }
}
class Pair{
    int distance;
    int[] array;
    Pair(int d,int[] a){
        this.distance = d;
        this.array = a;
    }
}