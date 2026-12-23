class Solution {
    public String countAndSay(int n) {
        String s ="1";

        for(int i=1;i<n;i++){
            StringBuilder str = new StringBuilder();
            int count = 1;

            for(int j=1;j<s.length();j++){
                if(s.charAt(j) == s.charAt(j-1)){
                    count++;
                }else{
                    str.append(count);
                    str.append(s.charAt(j-1));
                    count=1;
                }
            }
            str.append(count);
            str.append(s.charAt(s.length()-1));
            s=str.toString();
        }
        return s;
    }
}