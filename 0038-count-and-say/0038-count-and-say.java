class Solution {
    public String countAndSay(int n) {
        String ans="1";
        for(int x=0; x<n-1; x++){
            int count=1;
           StringBuilder sb= new StringBuilder();
           for(int i=0; i<ans.length(); i++){
            
                if(i+1< ans.length() && (ans.charAt(i)==ans.charAt(i+1))){
                    count++;
                }
                else{
                    sb.append(count);
                    sb.append(ans.charAt(i));
                    count=1;
                }
           }
        
        ans=sb.toString();
        }
        return ans;
        
    }
}