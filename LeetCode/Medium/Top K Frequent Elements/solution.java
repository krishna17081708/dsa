class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int []> pq = new PriorityQueue<>((a,b)->b[1]-a[1]);
        HashMap<Integer,Integer> map =new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer,Integer> e: map.entrySet()){
            pq.add(new int[]{e.getKey(),e.getValue()});
        }
        int op[]=new int[k];
        for(int i=0;i<k;i++){
            int arr[]=pq.poll();
            op[i]=arr[0];
        }
        return op;

    }
}