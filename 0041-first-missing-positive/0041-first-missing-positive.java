class Solution {
    public int firstMissingPositive(int[] nums) {
        HashSet <Integer> set = new HashSet<>();
        for(int x: nums)
        {
            set.add(x);
        }
        int min = 1;
        while(set.contains(min)){
            min++;
        }
        return min;
        
    }
}