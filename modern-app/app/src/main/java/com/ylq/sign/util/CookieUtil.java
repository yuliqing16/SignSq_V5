package com.ylq.sign.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Cookie parsing utility with proper bounds checking
 */
public class CookieUtil {
    
    private static final Pattern BDUSS_PATTERN = Pattern.compile("BDUSS=([^;]+)");
    private static final Pattern BAIDUID_PATTERN = Pattern.compile("BAIDUID=([^;]+)");
    
    /**
     * Extract BDUSS from cookie string safely
     */
    public static String extractBDUSS(String cookie) {
        if (cookie == null || cookie.isEmpty()) {
            return null;
        }
        
        try {
            Matcher matcher = BDUSS_PATTERN.matcher(cookie);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (Exception e) {
            // Handle regex or index errors gracefully
            return null;
        }
        
        return null;
    }
    
    /**
     * Extract BAIDUID from cookie string safely
     */
    public static String extractBAIDUID(String cookie) {
        if (cookie == null || cookie.isEmpty()) {
            return null;
        }
        
        try {
            Matcher matcher = BAIDUID_PATTERN.matcher(cookie);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (Exception e) {
            return null;
        }
        
        return null;
    }
    
    /**
     * Validate cookie format
     */
    public static boolean isValidCookie(String cookie) {
        return cookie != null && !cookie.isEmpty() && extractBDUSS(cookie) != null;
    }
}
