package com.example.mrb.common;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TextUtilsTest {
    @Test
    void capitalizes() {
        assertEquals("Edwin", TextUtils.capitalize("  eDWIN "));
        assertEquals("", TextUtils.capitalize(null));
    }

    @Test
    void shouts() {
        assertEquals("HELLO!", TextUtils.shout(" hello "));
        assertEquals("", TextUtils.shout(null));
        assertEquals("", TextUtils.shout("   "));
    }

    @Test
    void banner() {
        assertEquals("+----+\n| hi |\n+----+".replace("\n", System.lineSeparator()), TextUtils.banner("hi"));
    }
}
