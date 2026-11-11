class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> nums=new ArrayList<>();
         if (matrix.length == 0 || matrix[0].length == 0) {
        return nums;
    }
        int top=0;
        int bottom=matrix.length-1;
        int left=0;
        int right=matrix[0].length-1;
        while(top<=bottom&&left<=right){
            for(int r=left;r<=right;r++){
                nums.add(matrix[top][r]);
            }
            top++;
             for(int c=top;c<=bottom;c++){
                nums.add(matrix[c][right]);
            }
            right--;
            if(top<=bottom){
                for(int m=right;m>=left;m--){
                    nums.add(matrix[bottom][m]);
                }
                bottom--;
            }
            if(left<=right){
                for(int n=bottom;n>=top;n--){
                    nums.add(matrix[n][left]);
                }
                left++;
            }
        }
        return nums;
    }
}