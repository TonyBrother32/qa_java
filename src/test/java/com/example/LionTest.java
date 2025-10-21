package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LionTest {
    private Feline feline;

    @BeforeEach
    void setUp() throws Exception {
        feline = mock(Feline.class);
        when(feline.getKittens()).thenReturn(1);
        when(feline.getFood("Хищник")).thenReturn(List.of("Мясо", "Птицы", "Рыба"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Самец", "Самка"})
    void testValidConstructor(String sex) throws Exception {
        Lion lion = new Lion(sex, feline);
        assertNotNull(lion);
    }

    @ParameterizedTest
    @MethodSource("invalidSexProvider")
    void testInvalidConstructor(String sex) {
        Assertions.assertThrows(Exception.class, () -> new Lion(sex, feline));
    }

    private static Stream<Arguments> invalidSexProvider() {
        return Stream.of(
                Arguments.of("мальчик"),
                Arguments.of("девочка"),
                Arguments.of(""),
                Arguments.of("Неизвестно")
        );
    }

    @Test
    void testIsMaleLion() throws Exception {
        Lion maleLion = new Lion("Самец", feline);
        assertTrue(maleLion.doesHaveMane());
    }

    @Test
    void testIsFemaleLion() throws Exception {
        Lion femaleLion = new Lion("Самка", feline);
        assertFalse(femaleLion.doesHaveMane());
    }

    @Test
    void testGetKittens() throws Exception {
        Lion lion = new Lion("Самец", feline);
        assertEquals(1, lion.getKittens());
        verify(feline).getKittens();
    }

    @Test
    void testGetFood() throws Exception {
        Lion lion = new Lion("Самец", feline);
        List<String> expectedFood = List.of("Мясо", "Птицы", "Рыба");
        assertEquals(expectedFood, lion.getFood());
        verify(feline).getFood("Хищник");
    }

}