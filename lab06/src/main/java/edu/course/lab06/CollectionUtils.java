package edu.course.lab06;

import java.util.Collection;

public class CollectionUtils {
    public static <T> void copyAll(Collection<? extends T> src, Collection<? super T> dst) {
        for (T item : src) {
            dst.add(item);
        }
    }
}

