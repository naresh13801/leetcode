class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] result=new int[nums.length-k+1];
        int resultIndex=0;

        Deque<Integer> d= new ArrayDeque<>();

        for(int i=0; i<nums.length;i++){
            
            while(!d.isEmpty()&& nums[d.peekLast()]<=nums[i]){
                d.pollLast();
            }
            if(!d.isEmpty()&&i-k==d.peekFirst()){
                d.pollFirst();
            }

            d.offer(i);
            if(i>=k-1 ){
                result[resultIndex]=nums[d.peekFirst()];
                resultIndex++;
            }
        }

 return result;
    }
    
}