class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
        Set<Integer> hst = new HashSet<>();
        
        for(int i = 0; i<nums.length; i++){
            hst.add(nums[i]);    
        }
        
        int count = 1, max = 0;
        for(Integer i: hst){
            if(!hst.contains(i-1)){
                count = 1;
                int n = i;
                while(hst.contains(n+1)){
                    count++;
                    n++;
                }
                max = Math.max(count, max);
            }
        }
        return max;   
    }
}