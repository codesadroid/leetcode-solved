class Solution {
    public List<Integer> pascal(int row){
        List<Integer> arr = new ArrayList<>();
        long ans = 1;
        arr.add(1);
        for(int col = 1; col < row; col++){
            ans = ans * (row - col);
            ans = ans / col;
            arr.add((int)ans);
        }
        return arr;
    }
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> arr = new ArrayList<>();
        for(int i = 1; i <= numRows; i++){
            List<Integer> temp = pascal(i);
            arr.add(temp);
        }
        return arr;
    }
}