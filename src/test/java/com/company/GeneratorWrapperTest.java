package com.company;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static com.company.GeneratorWrapper.Generator;

@ExtendWith(MockitoExtension.class)
class GeneratorWrapperTest {

    @Test
    void whenGetNextIntShouldCallGenerator() {
        var wrapper = new GeneratorWrapper();

        try (MockedStatic<Generator> mockedStatic = mockStatic(Generator.class)) {
            mockedStatic
                    .when(Generator::generate)
                    .thenReturn(100);

            assertEquals(100, wrapper.getNextInt());

            mockedStatic
                    .verify(Generator::generate);
        }
    }

}