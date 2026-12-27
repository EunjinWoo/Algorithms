import java.util.*;

class Solution {
    public long solution(long n) {
        double m = Math.sqrt(n);
        if (m % 1 == 0) {
            return ((long) m+1)*((long) m+1);
        }
        
        return -1;
    }
}