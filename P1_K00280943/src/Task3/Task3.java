package Task3;

public class Task3 {
    public static void main(String[] args) {
        String string1 = "donkey";
        String string2 = "cat";
        ElementComparer<String> lambda1 = (s1, s2) -> s1.length() > s2.length();
        String longerString = ElementUtils.betterElement(string1, string2, lambda1);
        System.out.println(longerString);

        int num1 = 6;
        int num2 = 3;
        ElementComparer<Integer> lambda2 = (n1, n2) -> n1 < n2;
        int smallerInt = ElementUtils.betterElement(num1, num2, lambda2);
        System.out.println(smallerInt);
    }
}
