package algorithms;

import java.util.*;

class Solution {
    public int solution(String[] E) {
        // write your code in Java SE 8
        int i =0;
        Map<String, Integer> result = new HashMap<String, Integer>();

        for(String e: E){
            int len = e.length();
            if( (len > 0) && (e != "") && (e != "0") ){}

            if(result.containsKey(String.valueOf(len))){
                if(result.get(String.valueOf(len)) < 2){
                    result.put(String.valueOf(len),result.get(String.valueOf(len)) +1);
                }
                if(result.get(String.valueOf(len)) == 2){
                    for ( Map.Entry<String, Integer> entry : result.entrySet()) {
                        String key = entry.getKey();
                        Integer value = entry.getValue();
                        if(value < 2){
                            result.put(String.valueOf(key),result.get(String.valueOf(key)) +1);
                        }
                    }
                }
            }
            else{
                result.put(String.valueOf(len),1);
            }




        }
        for ( Map.Entry<String, Integer> entry : result.entrySet()) {
            String key = entry.getKey();
            Integer tab = entry.getValue();
            // do something with key and/or tab
        }
        return result.size();

    }
}
