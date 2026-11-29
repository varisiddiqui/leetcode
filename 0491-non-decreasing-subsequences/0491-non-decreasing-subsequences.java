class Solution {
    Set<List<Integer>> ans = new HashSet<>();
    public List<List<Integer>> findSubsequences(int[] nums) {
        allWays(0, new ArrayList<>(), nums);
        List<List<Integer>> li = new ArrayList<>(ans);
        return li;
    }

    public void allWays(int curr_idx, List<Integer> li, int nums[]){
        int n = nums.length;

        if(curr_idx == n){
            return;
        }
       
        for(int i=curr_idx; i<n; i++){
            if(li.size() == 0 || li.get(li.size()-1) <= nums[i]){
                li.add(nums[i]);
                if(li.size() > 1) ans.add(new ArrayList<>(li));
                allWays(i+1, li, nums);
                li.remove(li.size()-1);
            }
        }
    }
}