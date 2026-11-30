public class Solution_796_RotateString {
    public static void main(String[] args) {
        var s = "abcde";
        var goal = "cdeab";

        rotateString(s, goal);
    }

    /**
     * Перемещаем первый символ слова в конец
     * Сравниваем получившиеся слова
     */
    private static boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) return false;

        var sb = new StringBuilder(s);

        for (int i = 0; i < s.length(); i++) {
            var firstChar = sb.charAt(0);
            sb.deleteCharAt(0);
            // Перемещаем первый символ слова в конец
            sb.append(firstChar);

            if (goal.contentEquals(sb)) return true;
        }

        return false;
    }
}
