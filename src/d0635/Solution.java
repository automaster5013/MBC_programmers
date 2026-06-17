package d0635;
/*
class Solution {
    public int[] solution(int[] arr, int n) {
        int len = arr.length;

        int startIdx = (len % 2 != 0) ? 0 : 1;

        for (int i = startIdx; i < len; i += 2) {
            arr[i] += n;
        }

        return arr;
    }
}

class Solution {
    public int[] solution(int[] arr, int n) {
        for (int i = 0; i < arr.length; i++) {
            if ((arr.length % 2) != (i % 2)) {
                arr[i] += n;
            }
        }
        return arr;
    }
}

class Solution {
    public int[] solution(int[] arr, int n) {
        boolean isArrLenOdd = (arr.length & 1) == 1;

        for (int i = 0; i < arr.length; i++) {
            boolean isIdxEven = (i & 1) == 0;

            if ((isArrLenOdd && isIdxEven) || (!isArrLenOdd && !isIdxEven)) {
                arr[i] += n;
            }
        }
        return arr;
    }
}

class Solution {
    public int[] solution(int[] arr, int n) {
        int start = (arr.length % 2 != 0) ? 0 : 1;

        modifyArray(arr, n, start);
        return arr;
    }

    private void modifyArray(int[] arr, int n, int idx) {
        if (idx >= arr.length) {
            return;
        }
        arr[idx] += n;

        modifyArray(arr, n, idx + 2);
    }
}

 */
class Solution {
    public int[] solution(int[] arr, int n) {
        int len = arr.length;

        if (len % 2 != 0) {
            for (int i = 0; i < len; i += 2) {
                arr[i] += n;
            }
        }
        else {
            for (int i = 1; i < len; i += 2) {
                arr[i] += n;
            }
        }
        return arr;
    }
}





















