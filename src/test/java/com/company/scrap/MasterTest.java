package com.company.scrap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MasterTest {

    @Mock
    private Slave slave;

    @InjectMocks
    private Master master;

    @Test
    void whenCallMasterAShouldCallSlaveB() throws Exception {
        //optional stubbing
        doNothing().when(slave).b();

        var actual = master.a();

        assertEquals(1, actual);

        verify(slave).b();
    }

    @Test
    void whenCallMasterAShouldThrowException() throws Exception {
        doThrow(RuntimeException.class).when(slave).b();

        assertThrows(RuntimeException.class, () -> master.a());

        verify(slave).b();
    }

    @Test
    void whenCallMasterAMultipleTimesShouldThrowExceptionSecondTime() throws Exception {
        doNothing().doThrow(RuntimeException.class).when(slave).b();

        var actual = master.a();

        assertEquals(1, actual);

        assertThrows(RuntimeException.class, () -> master.a());

        verify(slave, times(2)).b();
    }

}