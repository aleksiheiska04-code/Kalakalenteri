package org.example.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    @Test
    void testCreateTask() {
        Task t = new Task("Pike", "Saimaa", 5.5);

        assertEquals("Pike", t.getFish());
        assertEquals("Saimaa", t.getLake());
        assertEquals(5.5, t.getWeight());
    }

    @Test
    void testSetters() {
        Task t = new Task("Pike", "Saimaa", 5.5);

        t.setFish("Perch");
        t.setLake("Inari");
        t.setWeight(2.3);

        assertEquals("Perch", t.getFish());
        assertEquals("Inari", t.getLake());
        assertEquals(2.3, t.getWeight());
    }
}