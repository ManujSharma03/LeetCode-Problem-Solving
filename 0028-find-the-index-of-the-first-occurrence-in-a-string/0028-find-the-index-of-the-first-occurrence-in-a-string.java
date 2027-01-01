class Solution {
    public int strStr(String haystack, String needle) {
        int count=0;
        int store=-1;
        if(!haystack.contains(needle)){
            return -1;
        }
        return haystack.indexOf(needle);
        
    }
}