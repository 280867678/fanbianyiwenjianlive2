package com.google.android.exoplayer2.util;

import java.util.Collection;

/* renamed from: com.google.android.exoplayer2.util.kt */
/* loaded from: classes5.dex */
public class C1581kt extends C1546jt {
    public static final <T> int OooOO0O(Iterable<? extends T> iterable, int i) {
        C1907tw.OooO0o0(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }
}
