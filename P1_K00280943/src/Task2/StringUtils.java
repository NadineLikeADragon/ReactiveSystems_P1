package Task2;

public class StringUtils {
    public static String betterString(String string1, String string2, StringComparer comparer) {
        boolean comparedValue = comparer.compare(string1, string2);
        return comparedValue ? string1 : string2;
    }
}
