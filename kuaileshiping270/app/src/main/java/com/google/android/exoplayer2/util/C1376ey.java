package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.ey */
/* loaded from: classes5.dex */
public class C1376ey extends C1339dy {
    public static final boolean OooO0Oo(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }
}
