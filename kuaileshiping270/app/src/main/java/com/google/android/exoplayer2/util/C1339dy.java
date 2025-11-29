package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.dy */
/* loaded from: classes5.dex */
public class C1339dy {
    public static final int OooO00o(int i) {
        if (2 <= i && 36 >= i) {
            return i;
        }
        throw new IllegalArgumentException("radix " + i + " was not in valid range " + new C1479hx(2, 36));
    }

    public static final int OooO0O0(char c, int i) {
        return Character.digit((int) c, i);
    }

    public static final boolean OooO0OO(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }
}
