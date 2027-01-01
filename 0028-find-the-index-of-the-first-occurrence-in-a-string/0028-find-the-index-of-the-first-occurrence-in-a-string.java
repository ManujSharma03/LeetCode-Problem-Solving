class Solution {
    public int strStr(String haystack, String needle) {
        int count=0;
        int store=-1;
        if(!haystack.contains(needle)){
            return -1;
        }
        for(int i=0;i<haystack.length();i++){

            if(haystack.charAt(i)==needle.charAt(count)){
                count++;
                if(count==needle.length()){
                    store=i-(needle.length()-1);
                    break;
                }
                
            }
            else{
                i = i - count;
                count=0;
            }
        }
        return store;
    }
}