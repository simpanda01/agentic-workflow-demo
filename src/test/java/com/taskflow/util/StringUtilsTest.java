package com.taskflow.util;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 * Tests for StringUtils (TaskFlow-specific methods only — see issue #17)
 */
public class StringUtilsTest {
    @Test
    public void testSanitize() {
        assertEquals("alert('xss')", StringUtils.sanitize("<script>alert('xss')</script>"));
        assertEquals("", StringUtils.sanitize(null));
    }
    @Test
    public void testToSnakeCase() {
        assertEquals("hello_world", StringUtils.toSnakeCase("helloWorld"));
        assertEquals("my_variable_name", StringUtils.toSnakeCase("myVariableName"));
    }
    @Test
    public void testGenerateId() {
        String id = StringUtils.generateId();
        assertNotNull(id);
        assertTrue(id.startsWith("TF-"));
    }
    @Test
    public void testIsValidEmail() {
        assertTrue(StringUtils.isValidEmail("test@example.com"));
        assertFalse(StringUtils.isValidEmail(null));
        assertFalse(StringUtils.isValidEmail("not-an-email"));
    }
    @Test
    public void testMaskSensitive() {
        assertEquals("1234****7890", StringUtils.maskSensitive("1234567890"));
        assertEquals("****", StringUtils.maskSensitive("ab"));
        assertEquals("****", StringUtils.maskSensitive(null));
    }
}
