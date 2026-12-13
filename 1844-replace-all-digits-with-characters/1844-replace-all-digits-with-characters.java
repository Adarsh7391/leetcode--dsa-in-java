class Solution {
    public String replaceDigits(String s) {
        String ns="";
        for(int i=0;i<s.length();i++){
            if(i%2==1){
                ns+=(char)(s.charAt(i-1)+s.charAt(i)-'0');
            }
            else ns+=s.charAt(i);
        }
        return ns;
    }
}