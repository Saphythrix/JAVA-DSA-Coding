class Solution {
    public int minGroups(int[][] intervals) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        pq.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int top[]=pq.peek();
            if(top[1]<intervals[i][0]){//non overlap reuse the group
                pq.poll();
            }
            pq.add(intervals[i]);
        }
        return pq.size();
    }
}