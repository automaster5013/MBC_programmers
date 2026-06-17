package d0632;
/*
class Solution {
    public String solution(String n_str) {
        int number = Integer.parseInt(n_str);

        return "" + number;
    }
}

class Solution {
    public String solution(String n_str) {
        StringBuilder sb = new StringBuilder();
        boolean startSaving = false;

        for (int i = 0; i < n_str.length(); i++) {
            char ch = n_str.charAt(i);

            if (!startSaving && ch != '0') {
                startSaving = true;
            }

            if (startSaving) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}

class Solution {
    public String solution(String n_str) {
        while (n_str.startsWith("0")) {
            n_str = n_str.substring(1);
        }
        return n_str;
    }
}

class Solution {
    public String solution(String n_str) {
        if (n_str.charAt(0) != '0') {
            return n_str;
        }
        return solution(n_str.substring(1));
    }
}
 */
class Solution {
    public String solution(String n_str) {
        int idx = 0;

        while (idx < n_str.length() && n_str.charAt(idx) == '0') {
            idx++;
        }

        return n_str.substring(idx);
    }
}