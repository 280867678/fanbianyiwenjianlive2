package com.amazonaws.services.p092s3.internal;

import java.util.regex.Pattern;

/* renamed from: com.amazonaws.services.s3.internal.BucketNameUtils */
/* loaded from: classes2.dex */
public enum BucketNameUtils {
    ;
    

    /* renamed from: a */
    private static final int f8340a = 3;

    /* renamed from: b */
    private static final int f8341b = 63;

    /* renamed from: c */
    private static final Pattern f8342c = Pattern.compile("(\\d+\\.){3}\\d+");

    public static void validateBucketName(String str) {
        m63333a(str, true);
    }

    public static boolean isValidV2BucketName(String str) {
        return m63333a(str, false);
    }

    public static boolean isDNSBucketName(String str) {
        return isValidV2BucketName(str);
    }

    /* renamed from: a */
    private static boolean m63333a(String str, boolean z) {
        if (str == null) {
            return m63332a(z, "Bucket name cannot be null");
        }
        if (str.length() < 3 || str.length() > 63) {
            return m63332a(z, "Bucket name should be between 3 and 63 characters long");
        }
        if (f8342c.matcher(str).matches()) {
            return m63332a(z, "Bucket name must not be formatted as an IP Address");
        }
        int i = 0;
        char c = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt >= 'A' && charAt <= 'Z') {
                return m63332a(z, "Bucket name should not contain uppercase characters");
            }
            if (charAt == ' ' || charAt == '\t' || charAt == '\r' || charAt == '\n') {
                return m63332a(z, "Bucket name should not contain white space");
            }
            if (charAt == '.') {
                if (c == 0) {
                    return m63332a(z, "Bucket name should not begin with a period");
                }
                if (c == '.') {
                    return m63332a(z, "Bucket name should not contain two adjacent periods");
                }
                if (c == '-') {
                    return m63332a(z, "Bucket name should not contain dashes next to periods");
                }
            } else if (charAt == '-') {
                if (c == '.') {
                    return m63332a(z, "Bucket name should not contain dashes next to periods");
                }
                if (c == 0) {
                    return m63332a(z, "Bucket name should not begin with a '-'");
                }
            } else if (charAt < '0' || ((charAt > '9' && charAt < 'a') || charAt > 'z')) {
                return m63332a(z, "Bucket name should not contain '" + charAt + "'");
            }
            i++;
            c = charAt;
        }
        if (c == '.' || c == '-') {
            return m63332a(z, "Bucket name should not end with '-' or '.'");
        }
        return !str.contains(".");
    }

    /* renamed from: a */
    private static boolean m63332a(boolean z, String str) {
        if (!z) {
            return false;
        }
        throw new IllegalArgumentException(str);
    }
}
