import java.util.*;

class Solution {
    public int solution(int[] cits) {
        Integer[] citations=Arrays.stream(cits).boxed().toArray(Integer[]::new);
        Arrays.sort(citations, Collections.reverseOrder());

        System.out.println(Arrays.toString(citations));
        int hIdx=0;

        // citations[i]번 이상 인용된 논문이 i+1편 이상이라면 break
        for(int i=0;i<citations.length;i++){
            if(citations[i]>=(i+1)){
                hIdx=(i+1);
            }
        }
        
        return hIdx;
    }
}