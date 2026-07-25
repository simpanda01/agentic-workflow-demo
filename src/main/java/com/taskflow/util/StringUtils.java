package com.taskflow.util;

/**
 * TaskFlow-specific string utilities.
 * Generic string helpers (isEmpty, isBlank, truncate, padRight, join, parseTags)
 * were removed in favor of org.apache.commons.lang3.StringUtils (see issue #17).
 * Remaining methods here have no Commons Lang3 equivalent.
 */
public class StringUtils {

    /**
     * Sanitize string for display
     * SECURITY: This is NOT proper HTML sanitization — see issue #8 for the real fix.
     */
    public static String sanitize(String input) {
        if (input == null) return "";
        return input.replace("<script>", "")
                     .replace("</script>", "")
                     .replace("<Script>", "")
                     .replace("</Script>", "");
    }

    /**
     * Convert camelCase to snake_case
     */
    public static String toSnakeCase(String camelCase) {
        if (camelCase == null) return null;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < camelCase.length(); i++) {
            char c = camelCase.charAt(i);
            if (Character.isUpperCase(c)) {
                if (i > 0) result.append('_');
                result.append(Character.toLowerCase(c));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    /**
     * Generate a "unique" ID
     * FIXME: This is not unique at all, just a timestamp
     */
    public static String generateId() {
        return "TF-" + System.currentTimeMillis();
    }

    /**
     * Validate email - extremely basic
     */
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    /**
     * Mask sensitive data for logging
     * FIXME: doesn't actually mask properly for short strings
     */
    public static String maskSensitive(String data) {
        if (data == null || data.length() < 4) return "****";
        return data.substring(0, 4) + "****" + data.substring(data.length() - 4);
    }
}
