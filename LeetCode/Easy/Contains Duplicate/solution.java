class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> unique=new HashSet<>();
        for(int num:nums){
            unique.add(num);
        }
        if(unique.size()==nums.length){
            return false;
        }
        else 
        return true;
    }
}