package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.sy */
/* loaded from: classes5.dex */
public class C1874sy extends C1837ry {
    public static final String OooooOO(String str, int i) {
        C1907tw.OooO0o0(str, "$this$drop");
        if (i >= 0) {
            String substring = str.substring(C1550jx.OooO0OO(i, str.length()));
            C1907tw.OooO0Oo(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }
}
