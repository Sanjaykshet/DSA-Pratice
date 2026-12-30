class Solution {
    public int leastInterval(char[] tasks, int n) {
        int len = tasks.length;
        PriorityQueue<Pair> heap = new PriorityQueue<>(
            (a,b) ->{
                if(a.count == b.count){
                    return Character.compare(a.alpha,b.alpha);
                }
                return Integer.compare(b.count,a.count);
            }
        );
        HashMap<Character,Integer> frequency = new HashMap<>();
        for(int i=0;i<tasks.length;i++){
            frequency.put(tasks[i],frequency.getOrDefault(tasks[i],0)+1);
        }

        for(Map.Entry<Character,Integer> m:frequency.entrySet()){
            heap.offer(new Pair(m.getValue(),m.getKey()));
        }
        int time = 0;
        while(!heap.isEmpty()){
            
            List<Pair> list = new ArrayList<>();

            for(int i=0;i<=n;i++){
                if(!heap.isEmpty()){ // if because suppose therre is only a -3 then first time you pop you decreement 3 to 2 and pop next element in heap there will be emplty so if condition is used then it goes to else if condition here idle time will get added until n+1 because list will have pair present in this time interval that can be used again
                    Pair p = heap.poll();

                    p.count = p.count-1;
                    time++;
                    if(p.count > 0){
                        list.add(p);
                    } 
                }else if(!list.isEmpty()){
                    time++; // 
                }
            }
            for(Pair p:list){
                heap.offer(p);
            }
        }
        return time;
    }
}
class Pair{
    int count;
    char alpha;

    Pair(int c,char a){
        this.count = c;
        this.alpha = a;
    }
}