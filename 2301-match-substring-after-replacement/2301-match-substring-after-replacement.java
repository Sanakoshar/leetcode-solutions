import java.util.*;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        Set<String> map = new HashSet<>();

        for (char[] m : mappings) {
            map.add(m[0] + "#" + m[1]);
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean ok = true;

            for (int j = 0; j < m; j++) {
                char sc = s.charAt(i + j);
                char subc = sub.charAt(j);

                if (sc == subc) continue;

                if (!map.contains(subc + "#" + sc)) {
                    ok = false;
                    break;
                }
            }

            if (ok) return true;
        }

        return false;
    }
}