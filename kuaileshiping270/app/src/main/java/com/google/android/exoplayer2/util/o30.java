package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final /* synthetic */ class o30 {
    public static final int OooO00o = Runtime.getRuntime().availableProcessors();

    public static final int OooO00o() {
        return OooO00o;
    }

    public static final String OooO0O0(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
