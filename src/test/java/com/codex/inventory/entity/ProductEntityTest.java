package com.codex.inventory.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductEntityTest {


    @Test
    void shouldReturnTrueWhenProductsHaveSameId() {

        // GIVEN
        Product p1 = new Product(
                1,
                "iPhone",
                "Mobile",
                1200,
                10
        );

        Product p2 = new Product(
                1,
                "Anything",
                "Anything",
                999,
                0
        );


        // WHEN & THEN
        assertEquals(p1, p2);
    }

    @Test
    void shouldReturnFalseWhenProductsHaveDifferentId() {

        // GIVEN
        Product p1 = new Product(
                1,
                "iPhone",
                "Mobile",
                1200,
                10
        );

        Product p2 = new Product(
                2,
                "Anything",
                "Anything",
                999,
                0
        );


        // WHEN & THEN
        assertNotEquals(p1, p2);
    }

    @Test
    void shouldReturnTrueWhenComparingSameProductObject() {

        // GIVEN
        Product product = new Product(
                1,
                "iPhone",
                "Mobile",
                1200,
                10
        );


        // WHEN & THEN
        assertEquals(product, product);
    }

    @Test
    void shouldReturnFalseWhenComparingWithNull() {

        // GIVEN
        Product product = new Product(
                1,
                "iPhone",
                "Mobile",
                1200,
                10
        );


        // WHEN & THEN
        assertNotEquals(product, null);
    }

    @Test
    void shouldReturnFalseWhenComparingDifferentObjectType() {

        // GIVEN
        Product product = new Product(
                1,
                "iPhone",
                "Mobile",
                1200,
                10
        );

        String anotherObject = "Product";


        // WHEN & THEN
        assertNotEquals(product, anotherObject);
    }

    @Test
    void shouldHaveSameHashCodeWhenProductsHaveSameId() {

        // GIVEN
        Product p1 = new Product(
                1,
                "iPhone",
                "Mobile",
                1200,
                10
        );

        Product p2 = new Product(
                1,
                "Anything",
                "Anything",
                999,
                0
        );


        // WHEN & THEN
        assertEquals(
                p1.hashCode(),
                p2.hashCode()
        );
    }

    @Test
    void shouldReturnDifferentHashCodeWhenProductsHaveDifferentId() {

        // GIVEN
        Product p1 = new Product(
                1,
                "iPhone",
                "Mobile",
                1200,
                10
        );

        Product p2 = new Product(
                2,
                "Anything",
                "Anything",
                999,
                0
        );


        // WHEN & THEN
        assertNotEquals(
                p1.hashCode(),
                p2.hashCode()
        );
    }
}