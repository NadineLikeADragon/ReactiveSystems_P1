package Task1;

import java.util.Arrays;
import java.util.Comparator;

public class Task1 {
    public Task1() {
        super();
    }

    public static void main(String[] args) {
        String[] stringList = new String[]{"pink", "blue", "green", "red", "yellow", "ecuadorean"};
        Comparator<String> byLengthComparator = (str1, str2) -> str1.length() - str2.length();
        Arrays.sort(stringList, byLengthComparator.reversed());
        System.out.println(Arrays.asList(stringList));
        Comparator<String> byCharacterComparator = (str1, str2) -> str1.charAt(0) - str2.charAt(0);
        Arrays.sort(stringList, byCharacterComparator);
        System.out.println(Arrays.asList(stringList));
        Comparator<String> byLetterComparator = (str1, str2) -> {
            if (str1.startsWith("e")) {
                return -1;
            } else if (str2.startsWith("e")) {
                return -1;
            } else if (str1.startsWith("E")) {
                return -1;
            } else {
                return str2.startsWith("E") ? -1 : str1.charAt(0) - str2.charAt(0);
            }
        };
        Arrays.sort(stringList, byLetterComparator);
        System.out.println(Arrays.asList(stringList));
    }
}

