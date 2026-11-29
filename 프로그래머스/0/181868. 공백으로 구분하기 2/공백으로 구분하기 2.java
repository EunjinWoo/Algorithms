import java.util.*;

class Solution {
    public String[] solution(String my_string) {
        ArrayList<String> list = new ArrayList<>();
        
        for (String s : my_string.split(" ")) {
            if(s != "") list.add(s);
        }
        
        return list.toArray(new String[0]);
    }
}
