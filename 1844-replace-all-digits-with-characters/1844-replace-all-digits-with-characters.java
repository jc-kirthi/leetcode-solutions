class Solution {
    public String replaceDigits(String s) {
        int i=0;
        StringBuilder st=new StringBuilder();
        while(i<s.length()){
            char c=s.charAt(i);
            if(Character.isDigit(c))
            {
                int p=s.charAt(i-1);
                int num= c-'0';
                int n = (p - '0') + num;
              st.insert(i,(char) (n + '0'));
            }
            else{
            st.append(c);
            }
            i++;
        }
        return st.toString();
    }
}