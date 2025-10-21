package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CatTest {
    private Cat cat;
    private Feline feline;

    @BeforeEach
    void setUp() throws Exception {
        feline = mock(Feline.class);

        when(feline.eatMeat()).thenReturn(List.of("Мясо", "Рыба", "Птицы"));

        cat = new Cat(feline);
    }

    @Test
    void testGetSound() {
        // Проверяем звук кошки
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    void testGetFood() throws Exception {
        // Проверяем получение списка еды
        List<String> expectedFood = List.of("Мясо", "Рыба", "Птицы");
        List<String> actualFood = cat.getFood();
        assertEquals(expectedFood, actualFood);
        verify(feline).eatMeat();
    }

    @Test
    void testNullPredator() {
        // Проверяем обработку null-значения
        Cat catWithNull = new Cat(null);
        assertThrows(NullPointerException.class, catWithNull::getFood);
    }

    @Test
    void testFoodListNotEmpty() throws Exception {
        // Проверяем, что список еды не пустой
        assertFalse(cat.getFood().isEmpty());
    }

    @Test
    void testFoodListSize() throws Exception {
        // Проверяем размер списка еды
        assertEquals(3, cat.getFood().size());
    }
}