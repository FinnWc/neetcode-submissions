class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone : stones) {
            pq.add(stone);
        }
        int x,y;
        while(pq.size() > 1) {
            x = pq.poll();
            y = pq.poll();
            if(x == y) {
                continue;
            } else if(x > y) {
                pq.add(x-y);
            }
        }
        if(pq.size() == 0) {
            return 0;
        }
        return pq.poll();

    }
}
