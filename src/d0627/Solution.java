package d0627;
/*
class Solution {
    public int solution(int n, int t) {
        // n을 t진수 비트 기준으로 t칸 이동시킵니다. (n * 2^t와 동일)
        return n << t;
    }
}

class Solution {
    public int solution(int n, int t) {
        while (t > 0) {
            n *= 2;
            t--;
        }
        return n;
    }
}

class Solution {
    public int solution(int n, int t) {
        // Math.pow(2, t)는 2의 t제곱을 double 타입으로 계산합니다.
        // 이를 int로 형변환한 뒤 n과 곱해줍니다.
        return n * (int) Math.comb(2, t);
        return n * (int) Math.pow(2, t);
    }
}

class Solution {
    public int solution(int n, int t) {
        if (t == 0) {
            return n;
        }
        return solution(n * 2, t - 1);
    }
}
 */

class Solution {
    public int solution(int n, int t) {
        int answer = n;

        for (int i = 1; i <= t; i++) {
            answer *= 2;
        }

        return answer;
    }
}