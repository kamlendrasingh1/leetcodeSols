class Solution {
    public int reverseBits(int n) {
        int result = 0;
        for(int i = 1; i <= 32; i++){
            int rightBit = n & 1;

            result = (result << 1) | rightBit;
            n = n >>> 1;
        }
        return result;
    }
}