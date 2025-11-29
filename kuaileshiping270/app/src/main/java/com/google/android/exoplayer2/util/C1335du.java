package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.du */
/* loaded from: classes5.dex */
public class C1335du {
    public static final <T extends Comparable<?>> int OooO00o(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return t.compareTo(t2);
    }
}
