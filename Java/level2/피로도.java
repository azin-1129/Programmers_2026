import java.util.*;

class Solution {
    static int answer;
    static int N;
    static boolean[] visited;
    static int[][] dungeons;
    public static int solution(int k, int[][] dg) {
        answer=0;
        N=dg.length;
        visited=new boolean[N];
        dungeons=dg;
        // k: 현재 피로도
        // dungeons[0]: 최소 필요 피로도
        // dungeons[1]: 소모 피로도
        
        // 탐험시 k는 dungeons[0] 이상이어야 하며, 탐험 시 dungeons[1] 만큼 차감
        perm(0, 0, 0, k);
        return answer;
    }
    // cnt: 탐험한 던전 수 누적
    // depth: 조회한 원소 카운트
    static void perm(int start, int depth, int cnt, int current){
        if(depth==N){
            answer=Math.max(answer, cnt);
            return;
        }
        
        for(int i=0;i<dungeons.length;i++){
            if(!visited[i]){
                visited[i]=true;
                if(current>=dungeons[i][0]){
                    perm(i+1, depth+1, cnt+1, current-dungeons[i][1]);
                }else{
                    perm(i+1, depth+1, cnt, current); // 탐험은 하지않음
                }
                visited[i]=false;
            }

        }
        
    }
}
