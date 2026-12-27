import java.util.*;

class Solution {
    public int[] solution(long n) {
        String nStr = String.valueOf(n);
        int[] answer = new int[nStr.length()];
        
        for (int i=0; i<nStr.length(); i++) {
            answer[i] = Character.getNumericValue(nStr.charAt(nStr.length()-1-i));
        }
        
        return answer;
    }
}