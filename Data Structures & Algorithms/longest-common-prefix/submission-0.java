class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length == 0) return "";
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length - 1];
        int length = 0;
        while(length < first.length() && length < last.length() && first.charAt(length) == last.charAt(length)){
            length++;
        }
        return first.substring(0,length);
    }
}