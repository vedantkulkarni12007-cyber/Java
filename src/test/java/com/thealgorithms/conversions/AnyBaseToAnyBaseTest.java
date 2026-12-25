package com.thealgorithms.conversions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AnyBaseToAnyBaseTest {

    @ParameterizedTest
    @CsvSource({
        "0, 2",
        "10101, 2",
        "777, 8",
        "1234567890, 10",
        "1A2F, 16",
        "09AZ, 36",
    })
    void testValidForBaseReturnsTrue(String number, int base) {
        assertTrue(AnyBaseToAnyBase.validForBase(number, base));
    }

    @ParameterizedTest
    @CsvSource({
        "102, 2",
        "89, 8",
        "1A, 10",
        "1G, 16",
        "a, 16",
        "12#4, 36",
    })
    void testValidForBaseReturnsFalse(String number, int base) {
        assertFalse(AnyBaseToAnyBase.validForBase(number, base));
    }

    @ParameterizedTest
    @CsvSource({
        "0, 2, 10, 0",
        "0, 16, 36, 0",
        "1010, 2, 10, 10",
        "10, 10, 2, 1010",
        "FF, 16, 10, 255",
        "255, 10, 16, FF",
        "FF, 16, 2, 11111111",
        "11111111, 2, 16, FF",
        "77, 8, 16, 3F",
        "Z, 36, 10, 35",
        "35, 10, 36, Z",
        "10, 36, 10, 36",
        "JAVA, 36, 16, DCAA2",
        "1A3, 16, 16, 1A3",
    })
    void testBase2BaseConversions(String number, int fromBase, int toBase, String expected) {
        assertEquals(expected, AnyBaseToAnyBase.base2base(number, fromBase, toBase));
    }

    @Test
    void testBoundaryBases() {
        assertEquals("100011", AnyBaseToAnyBase.base2base("Z", 36, 2));
        assertEquals("Z", AnyBaseToAnyBase.base2base("100011", 2, 36));
    }
}
