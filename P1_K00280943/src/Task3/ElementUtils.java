package Task3;

import Task2.StringComparer;

import javax.lang.model.element.Element;

public class ElementUtils {
    public static <E> E betterElement(E em1, E em2, ElementComparer<E> comparer){
        boolean comparedValue = comparer.ElementCompare(em1, em2);
        return comparedValue ? em1 : em2;
    }
}
