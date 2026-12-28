class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int w1 =-1, w2 = -1, c1 = 0, c2 = 0;
        for(int i = 0; i < n; i++){
            if(c1 == 0 && nums[i] != w2){
                w1 = nums[i];
                c1 = 1;
            }
            else if (c2 == 0 && nums[i] != w1){
                w2 = nums[i];
                c2 = 1;
            }
            else if(nums[i] == w1){
                c1++;
            }
            else if(nums[i] == w2){
                c2++;
            }
            else{
                c1--;
                c2--;
            }
        }
        int req = (int)Math.floor(n/3);
        c1 = 0; c2 = 0;
        for(int i = 0; i < n; i++){
            if(nums[i] == w1){
                c1++;
            }
            else if(nums[i] == w2){
                c2++;
            }
        }
        List<Integer> ans = new ArrayList<>();
        if(c1 > req){
            ans.add(w1);
        }
        if(c2 > req){
            ans.add(w2);
        }
        return ans;
    }
}