
class Solution {
    record ArrayEntry(int id, int[] data) {}
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<ArrayEntry> pq = new PriorityQueue<>(Comparator.comparingInt(ArrayEntry::id));
        for(int i = 0; i < points.length; i++) {
            int x = points[i][0];
            int y = points[i][1];
            int distance = x*x + y*y;
            pq.add(new ArrayEntry(distance,new int[]{x,y}));
        }
        int[][] ans = new int[k][2];
        for(int i = 0; i < k; i++) {
            ArrayEntry data = pq.poll();
            int[] arr = data.data();
            ans[i] = arr;
        }
        return ans;
    }
}
