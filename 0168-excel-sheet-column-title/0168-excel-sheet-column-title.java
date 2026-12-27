class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        while(columnNumber > 0){
            columnNumber = columnNumber - 1;
            int rem = columnNumber % 26;
            //find the corresponding mapping for the remainder
            char ch = (char) ('A' + rem);
            sb.append(ch);
            columnNumber = columnNumber / 26;
        }
        return sb.reverse().toString();
    }
}