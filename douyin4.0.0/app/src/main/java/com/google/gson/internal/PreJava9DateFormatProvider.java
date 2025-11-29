package com.google.gson.internal;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.google.gson.internal.i */
/* loaded from: classes2.dex */
public class PreJava9DateFormatProvider {
    /* renamed from: a */
    public static DateFormat m16149a(int i) {
        return new SimpleDateFormat(m16147b(i), Locale.US);
    }

    /* renamed from: a */
    public static DateFormat m16148a(int i, int i2) {
        return new SimpleDateFormat(m16146c(i) + " " + m16145d(i2), Locale.US);
    }

    /* renamed from: b */
    private static String m16147b(int i) {
        switch (i) {
            case 0:
                return "EEEE, MMMM d, y";
            case 1:
                return "MMMM d, y";
            case 2:
                return "MMM d, y";
            case 3:
                return "M/d/yy";
            default:
                throw new IllegalArgumentException("Unknown DateFormat style: " + i);
        }
    }

    /* renamed from: c */
    private static String m16146c(int i) {
        switch (i) {
            case 0:
                return "EEEE, MMMM d, yyyy";
            case 1:
                return "MMMM d, yyyy";
            case 2:
                return "MMM d, yyyy";
            case 3:
                return "M/d/yy";
            default:
                throw new IllegalArgumentException("Unknown DateFormat style: " + i);
        }
    }

    /* renamed from: d */
    private static String m16145d(int i) {
        switch (i) {
            case 0:
            case 1:
                return "h:mm:ss a z";
            case 2:
                return "h:mm:ss a";
            case 3:
                return "h:mm a";
            default:
                throw new IllegalArgumentException("Unknown DateFormat style: " + i);
        }
    }
}
