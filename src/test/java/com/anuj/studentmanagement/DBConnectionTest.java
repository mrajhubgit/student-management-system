package com.anuj.studentmanagement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DBConnectionTest {

    @Test
    void settingFallsBackWhenUnsetOrBlank() {
        assertEquals("fallback", DBConnection.setting(null, "fallback"));
        assertEquals("fallback", DBConnection.setting("   ", "fallback"));
    }

    @Test
    void settingTrimsConfiguredValue() {
        assertEquals("jdbc:mysql://db:3306/school",
                DBConnection.setting("  jdbc:mysql://db:3306/school ",
                        "fallback"));
    }
}
