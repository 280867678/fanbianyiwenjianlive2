package com.snail.antifake.jni;

/* loaded from: classes.dex */
public class PropertiesGet {
    static {
        System.loadLibrary("property_get");
    }

    /* renamed from: a */
    public static String m27163a(String str) {
        return native_get(str);
    }

    private static native String native_get(String str);
}
