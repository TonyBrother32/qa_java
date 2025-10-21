package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FelineTest {
    private Feline feline;

    @BeforeEach
    void setUp() {
        feline = new Feline();
    }

    @Test
    void testGetFamily() {
        // Проверка метода получения семейства
        assertEquals("Кошачьи", feline.getFamily());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 5, 10})
    void testGetKittens(int kittensCount) {
        // Проверка метода получения количества котят в зависимости от переданного значения
        assertEquals(kittensCount, feline.getKittens(kittensCount));
    }

    @Test
    void testDefaultGetKittens() {
        // Проверка метода получения количества котят по умолчанию
        assertEquals(1, feline.getKittens());
    }

    @Test
    void testEatMeat() throws Exception {
        // Проверка метода поедания мяса
        List<String> food = feline.eatMeat();
        assertNotNull(food);
        assertFalse(food.isEmpty());
    }

    @Test
    void testEatMeatException() {
        // Проверка обработки исключений
        try {
            feline.eatMeat();
        } catch (Exception e) {
            fail("Не должно быть исключения");
        }
    }

}