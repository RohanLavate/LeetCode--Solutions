class Solution {
    public int myAtoi(String s) {
      long num=0;
      int i=0;
      int sign=1;
    while(i < s.length() && s.charAt(i) == ' ') {
            i++;
     }

    if(i<s.length() && s.charAt(i)=='-'){
        sign=-1;
        i++;
      }
    else if(i<s.length() && s.charAt(i)=='+'){
        sign=1;
        i++;
      }

      while(i<s.length()&& s.charAt(i)>='0' && s.charAt(i)<='9'){
        char ch= s.charAt(i);
        int digit=ch-'0';

       if(sign == 1 && num * 10 + digit > Integer.MAX_VALUE) {
      return Integer.MAX_VALUE;
       }

        if(sign == -1 && num * 10 + digit > 2147483648L) {
          return Integer.MIN_VALUE;
       }
        num=num*10+digit;
        i++;
      }
      return (int)num*sign;
    }
}