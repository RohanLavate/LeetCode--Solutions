class Solution {
    public int maxDepth(String s) {
        int countx =0;
       // int county=0;
        int max=Integer.MIN_VALUE;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='('){
                countx++;
            }
            if(s.charAt(i)==')'){
                countx--;
            }
        
            max=Math.max(max,countx);

        }
        return max;
    }
}