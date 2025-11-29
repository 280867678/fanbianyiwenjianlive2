package com.google.android.exoplayer2.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.it */
/* loaded from: classes5.dex */
public class C1510it {
    public static final <T> Object[] OooO00o(T[] tArr, boolean z) {
        C1907tw.OooO0o0(tArr, "$this$copyToArrayOfAny");
        if (z && C1907tw.OooO00o(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] copyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        C1907tw.OooO0Oo(copyOf, "java.util.Arrays.copyOf(… Array<Any?>::class.java)");
        return copyOf;
    }

    public static final <T> List<T> OooO0O0(T t) {
        List<T> singletonList = Collections.singletonList(t);
        C1907tw.OooO0Oo(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }

    public static final <T> List<T> OooO0OO(Iterable<? extends T> iterable) {
        C1907tw.OooO0o0(iterable, "$this$shuffled");
        List<T> OooOoO0 = C1832rt.OooOoO0(iterable);
        Collections.shuffle(OooOoO0);
        return OooOoO0;
    }
}
