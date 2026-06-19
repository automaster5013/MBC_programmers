package Q_0642;
/*
import java.util.ArrayList;
import java.util.List;

class Solution {
    public String[] solution(String myStr) {
        String[] tokens = myStr.split("[abc]");

        List<String> list = new ArrayList<>();

        for (String token : tokens) {
            if (!token.isEmpty()) {
                list.add(token);
            }
        }

        if (list.isEmpty()) {
            return new String[]{"EMPTY"};
        }

        String[] answer = new int[list.size()];
        return list.toArray(new String[0]);
    }
}

class Solution {
    public String[] solution(String myStr) {
        String[] tokens = myStr.split("[abc]");

        int validCount = 0;
        for (String token : tokens) {
            if (!token.isEmpty()) {
                validCount++;
            }
        }

        if (validCount == 0) {
            return new String[]{"EMPTY"};
        }

        String[] answer = new String[validCount];
        int idx = 0;
        for (String token : tokens) {
            if (!token.isEmpty()) {
                answer[idx++] = token;
            }
        }

        return answer;
    }
}

class Solution {
    public String[] solution(String myStr) {
        myStr = myStr.replace('b', 'a').replace('c', 'a');

        myStr = myStr.replaceAll("a+", " ").trim();

        if (myStr.isEmpty()) {
            return new String[]{"EMPTY"};
        }

        return myStr.split(" ");
    }
}

import java.util.ArrayList;
import java.util.List;

class Solution {
    public String[] solution(String myStr) {
        List<String> resultList = new ArrayList<>();
        StringBuilder currentWord = new StringBuilder();

        for (int i = 0; i < myStr.length(); i++) {
            char ch = myStr.charAt(i);

            if (ch == 'a' || ch == 'b' || ch == 'c') {
                if (currentWord.length() > 0) {
                    resultList.add(currentWord.toString());
                    currentWord.setLength(0);
                }
            }
            else {
                currentWord.append(ch);
            }
        }

        if (currentWord.length() > 0) {
            resultList.add(currentWord.toString());
        }

        if (resultList.isEmpty()) {
            return new String[]{"EMPTY"};
        }

        return resultList.toArray(new String[0]);
    }
}

class Solution {
    public String[] solution(String myStr) {
        String[] splitArr = myStr.split("[abc]");

        String[] filtered = java.util.Arrays.stream(splitArr)
            .filter(token -> !token.isEmpty())
            .toArray(String[]::new);

        return (filtered.length == 0) ? new String[]{"EMPTY"} : filtered;
    }
}
 */


class Solution {
    public String[] solution(String myStr) {
        myStr = myStr.replace('b', 'a').replace('c', 'a');

        myStr = myStr.replaceAll("a+", " ").trim();

        if (myStr.isEmpty()) {
            return new String[]{"EMPTY"};
        }

        return myStr.split(" ");
    }
}


















