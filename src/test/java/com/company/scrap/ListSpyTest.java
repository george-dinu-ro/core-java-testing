package com.company.scrap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListSpyTest {

    @Spy
    private final List<String> list = new ArrayList<>();

    @Test
    void whenUseSpyShouldUseDoReturn() {
        //on partial mocking is recommended to use doReturn().when() because the requested method will not be executed on real object
        doReturn(3)
                .when(list)
                .size();

        list.add("one");
        list.add("two");

        assertEquals(3, list.size());
    }

    @Test
    void whenUseSpyShouldNotUseThenReturn() {
        //on partial mocking is not recommended to use when().thenReturn() because the requested method will be executed on real object
        when(list.size())
                .thenReturn(3);

        list.add("one");
        list.add("two");

        assertEquals(3, list.size());
    }

    @Test
    void whenUseSpyShouldUseDoReturnV1() {
        doReturn("a")
                .when(list)
                .getFirst();

        /*
        will throw NoSuchElementException
        when(list.getFirst())
                .thenReturn("a");
        */

        assertEquals("a", list.getFirst());
    }

    @Test
    void whenUseSpyShouldUseDoReturnV2() {
        doReturn("a")
                .when(list)
                .get(0);

        /*
        will throw IndexOutOfBoundsException
        when(list.get(0))
                .thenReturn("a");
        */

        assertEquals("a", list.get(0));
    }

}
