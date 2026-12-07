import java.util.*;

class Solution {
    public int solution(String[][] clothes) {
        HashMap<String, Integer> hm=new HashMap<>();
        for(String[] cloth : clothes){
            String category=cloth[1];
            String clothName=cloth[0];
            if(hm.containsKey(category)){
                hm.put(category, hm.get(category)+1);
            }else{
                hm.put(category, 1);
            }
        }
        
        int answer=1;
        for(Map.Entry<String, Integer> entry : hm.entrySet()){
            answer*=(entry.getValue()+1); // 1 : 안입음 케이스를 카테고리에 추가
        }

        return answer-1; // 곱한 결과에서 안입음 케이스만 곱한 경우를 제거
    }
}