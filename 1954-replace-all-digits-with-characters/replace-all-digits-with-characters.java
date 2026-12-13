class Solution {
    public String replaceDigits(String s) {
        char[] c=s.toCharArray();
        for(int i=1;i<c.length;i+=2){
            c[i]=(char) (c[i] + c[i-1] - '0');
        }
        return new String(c);
    }
}