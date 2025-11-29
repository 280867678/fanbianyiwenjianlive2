package com.amazonaws.services.s3.internal;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public enum BucketNameUtils {
    ;
    
    private static final Pattern a = Pattern.compile("(\\d+\\.){3}\\d+");

    private static boolean a(String str, boolean z) {
        if (str == null) {
            return a(z, "Bucket name cannot be null");
        }
        if (str.length() < 3 || str.length() > 63) {
            return a(z, "Bucket name should be between 3 and 63 characters long");
        }
        if (a.matcher(str).matches()) {
            return a(z, "Bucket name must not be formatted as an IP Address");
        }
        int i = 0;
        char c = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt >= 'A' && charAt <= 'Z') {
                return a(z, "Bucket name should not contain uppercase characters");
            }
            if (charAt == ' ' || charAt == '\t' || charAt == '\r' || charAt == '\n') {
                return a(z, "Bucket name should not contain white space");
            }
            if (charAt == '.') {
                if (c == 0) {
                    return a(z, "Bucket name should not begin with a period");
                }
                if (c == '.') {
                    return a(z, "Bucket name should not contain two adjacent periods");
                }
                if (c == '-') {
                    return a(z, "Bucket name should not contain dashes next to periods");
                }
            } else if (charAt == '-') {
                if (c == '.') {
                    return a(z, "Bucket name should not contain dashes next to periods");
                }
                if (c == 0) {
                    return a(z, "Bucket name should not begin with a '-'");
                }
            } else if (charAt < '0' || ((charAt > '9' && charAt < 'a') || charAt > 'z')) {
                return a(z, "Bucket name should not contain '" + charAt + "'");
            }
            i++;
            c = charAt;
        }
        if (c == '.' || c == '-') {
            return a(z, "Bucket name should not end with '-' or '.'");
        }
        return !str.contains(InstructionFileId.DOT);
    }

    public static boolean isDNSBucketName(String str) {
        return isValidV2BucketName(str);
    }

    public static boolean isValidV2BucketName(String str) {
        return a(str, false);
    }

    public static void validateBucketName(String str) {
        a(str, true);
    }

    private static boolean a(boolean z, String str) {
        if (!z) {
            return false;
        }
        throw new IllegalArgumentException(str);
    }
}
