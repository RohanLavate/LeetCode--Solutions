class Solution {
    public boolean isPalindrome(String s) {
        if(s.length()==1){
            return true;
        }
        String str=s.replaceAll("[^a-zA-Z0-9]", ""); 
        str=str.toLowerCase();
        
        // char arr[] = str.toCharArray();
        // char x[]=new char[s.length()];

        
        // for(int i=str.length()-1; i>=0; i--){
        //    for(int j=0; j<str.length(); j++){
        //     x[j]=arr[i];
        //    }
          
        // }
        // if(x==arr){
        //     return true;
        // }
        // return false;
       
        int i=0;
        int j=str.length()-1;
        // if(str.length()%2!=0){
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            i++;
            j--;
       // }
        }
        return true;
    }
}