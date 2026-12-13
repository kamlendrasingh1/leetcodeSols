class Solution {
    public int lengthOfLastWord(String s) {
        String[] res = s.split("[\\s]+");
String s2 = res[res.length-1];
return s2.length();
    }
}