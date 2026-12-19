class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder(s);
        
        for (String word : words) {
            
            if (sb.indexOf(word) == 0) 
                sb.delete(0, word.length()); 
            else 
                return false;
            
            if (sb.length() == 0)
                return true;
            
        }
        
        return false;
    }
}
