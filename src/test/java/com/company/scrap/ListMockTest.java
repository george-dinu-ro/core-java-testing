package com.company.scrap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListMockTest {

    @Mock
    private ArrayList<String> list;

    @Test
    void whenUseMockMayUseDoReturn() {
        doReturn(3)
                .when(list)
                .size();

        list.add("one");
        list.add("two");

        assertEquals(3, list.size());
    }

    @Test
    void whenUseMockMayUseThenReturn() {
        when(list.size())
                .thenReturn(3);

        list.add("one");
        list.add("two");

        assertEquals(3, list.size());
    }

    @Test
    void whenUseMockMayCallRealMethodV() {
        when(list.size())
                .thenCallRealMethod();

        assertEquals(0, list.size());
    }

    @Test
    void whenUseMockMayUseDoReturnV1() {
        doReturn("a")
                .when(list)
                .getFirst();

        assertEquals("a", list.getFirst());
    }

    @Test
    void whenUseMockMayUseDoReturnV2() {
        when(list.getFirst())
                .thenReturn("a");

        assertEquals("a", list.getFirst());
    }

    @Test
    void whenUseMockMayUseDoReturnV3() {
        doReturn("a")
                .when(list)
                .get(0);

        assertEquals("a", list.get(0));
    }

    @Test
    void whenUseMockMayUseDoReturnV4() {
        when(list.get(0))
                .thenReturn("a");

        assertEquals("a", list.get(0));
    }

}
