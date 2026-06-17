package d0622;
/*
class Solution {
    public int[] solution(int[] num_list) {
        int len = num_list.length;
        int[] answer = new int[len];

        for (int i = 0, j = len - 1; i < len; i++, j--) {
            answer[i] = num_list[j];
        }

        return answer;
    }
}

class Solution {
    public int[] solution(int[] num_list) {
        int len = num_list.length;
        int[] answer = new int[len];

        for (int i = 0; i < len; i++) {
            answer[i] = num_list[len - 1 - i];
        }

        return answer;
    }
}

class Solution {
    public int[] solution(int[] num_list) {
        int len = num_list.length;
        int[] answer = new int[len];

        for (int i = 0; i < len; i++) {
            answer[i] = num_list[i];
        }

        for (int i = 0; i < len / 2; i++) {
            int temp = answer[i];
            answer[i] = answer[len - 1 - i];
            answer[len - 1 - i] = temp;
        }

        return answer;
    }
}

class Solution {
    public int[] solution(int[] num_list) {
        int[] answer = new int[num_list.length];

        int idx = answer.length - 1;

        for (int num : num_list) {
            answer[idx--] = num;
        }

        return answer;
    }
}

class Solution {
    public int[] solution(int[] num_list) {
        int[] answer = new int[num_list.length];
        reverse(num_list, answer, 0);
        return answer;
    }

    private void reverse(int[] src, int[] dest, int srcIdx) {
        if (srcIdx == src.length) {
            return;
        }

        reverse(src, dest, srcIdx + 1);

        dest[src.length - 1 - srcIdx] = src[srcIdx];
    }
}
*/

class Solution {
    public int[] solution(int[] num_list) {
        int len = num_list.length;
        int[] answer = new int[len];

        for (int i = 0, j = len - 1; i < len; i++, j--) {
            answer[i] = num_list[j];
        }

        return answer;
    }
}











