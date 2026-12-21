class Solution {
    public String reverseWords(String s) {
        String[] parts = s.trim().split("\\s+");
        StringBuilder str = new StringBuilder();
        
        for (int i = parts.length -1; i >-1; i--){
                if (i< parts.length - 1){
                    str.append(" ");
                   
                }
                
             str.append(parts[i]);
        }
       
        return str.toString();
    }
}
