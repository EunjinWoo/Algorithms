import java.util.*;

class Solution {
    public long solution(long n) {
        String aStr = "";
        String nStr = String.valueOf(n);
        char[] arr = new char[nStr.length()];
        
        for (int i=0; i<nStr.length(); i++) {
            arr[i] = nStr.charAt(i);
        }
        
        Arrays.sort(arr);
        
        for (int i=0; i<nStr.length(); i++) {
            aStr += arr[nStr.length() -1 -i];
        }
        
        return Long.parseLong(aStr);
    }
}