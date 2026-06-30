package uiUtility;

public class decUtil {

    public static String deCrypt(String enString) {
        StringBuilder ns = new StringBuilder();
        for (char c : enString.toCharArray()) {
            if (c == 'z') ns.append('a');
            else if (c == 'Y') ns.append('A');
            else if (c == 'Z') ns.append('B');
            else if (c == '@') ns.append('@');
            else if (Character.isLetterOrDigit(c)) {
                if (Character.isLowerCase(c)) ns.append((char) (c + 1));
                else if (Character.isUpperCase(c)) ns.append((char) (c + 2));
                else if (Character.isDigit(c)) ns.append(c == '0' ? '9' : (char) (c - 1));
            }
        }
        return ns.toString();
    }
}