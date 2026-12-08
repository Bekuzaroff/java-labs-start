package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class TestStringList {
    @Test
    public void testStreamWithStringList(){
        List<String> lst = new ArrayList<>(List.of("java", "", "git", "maven", "api"));


        ArrayList<String> copy = new ArrayList<>(lst);

        List<String> actual = lst.stream()
                .filter((s) -> !s.isEmpty())
                .map(s -> s.toUpperCase()).sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                        .toList();

        List<String> expected = new ArrayList<>(List.of("API", "GIT", "JAVA", "MAVEN"));
        assertEquals(expected, actual);
        assertEquals(lst, copy);

    }
}
