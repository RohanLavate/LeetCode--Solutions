class Solution {
    public List<String> generateParenthesis(int n) {
        ArrayList<String>List=new ArrayList<>();

        helper(n, "", List, 0,0);
        return List;

    }
    public void helper(int n , String str, ArrayList<String>List , int open, int close){
        if(str.length()==2*n){
            List.add(str);
            return;
        }
        if(open<n){
           
            helper(n, str+"(", List, open+1 , close);
        }
        if(close<open){
           
             helper(n, str+")", List, open , close+1);
        }
      

    }
}