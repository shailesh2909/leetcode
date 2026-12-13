class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder str = new StringBuilder(s);

        for(int i = 1; i < s.length(); i = i+2)
        {
            str.setCharAt(i, (char)(str.charAt(i - 1) + (str.charAt(i) - '0')));
        }

        return str.toString();
    }
}