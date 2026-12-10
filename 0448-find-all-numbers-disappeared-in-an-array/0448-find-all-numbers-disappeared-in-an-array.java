// Brute force
// class Solution {
//     public List<Integer> findDisappearedNumbers(int[] nums) {
//         ArrayList <Integer> Ans = new ArrayList<>();
//         for(int  i = 1; i<=nums.length; i++){
//             boolean found = false;
//             for(int j = 0; j<nums.length; j++){
//                 if(nums[j]==i){
//                     found = true;
//                     break;
//                 }

//             }
//             if(!found){
//                 Ans.add(i);
//             }
//         }
//         return Ans;

        
//     }
// }

// Optimized
class Solution{
    public List<Integer> findDisappearedNumbers(int[]nums){
        List<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for(int num:nums){
            set.add(num);
        }
        for(int i =1; i<=nums.length; i++){
            if(!set.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
}