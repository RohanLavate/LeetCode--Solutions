class Solution {
    public String replaceDigits(String s) {
        // for(int i=1; i<s.length(); i=i+2){
        //     for(char ch='b'; ch<'z'; ch++){
        //        s=s.replace(s.charAt(i), ch);
        //     }
        // }
        // return s;
        StringBuilder sb=new StringBuilder(s);
        for(int i=1; i<s.length(); i=i+2){
           char ch=s.charAt(i-1);
           int x=s.charAt(i)-'0';
           for(int j=0; j<x; j++){
            ch++;
           }
           sb.setCharAt(i, ch);
        }
        return sb.toString();
    }
}