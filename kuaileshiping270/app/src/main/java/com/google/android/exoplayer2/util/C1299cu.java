package com.google.android.exoplayer2.util;

import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.cu */
/* loaded from: classes5.dex */
public class C1299cu extends C1262bu {
    public static final <T> Set<T> OooO0O0() {
        return C1977vt.OooO0Oo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Set<T> OooO0OO(Set<? extends T> set) {
        C1907tw.OooO0o0(set, "$this$optimizeReadOnlySet");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : C1262bu.OooO00o(set.iterator().next());
        }
        return OooO0O0();
    }

    public static final <T> Set<T> OooO0Oo(T... tArr) {
        C1907tw.OooO0o0(tArr, "elements");
        return tArr.length > 0 ? C1406ft.OooOO0o(tArr) : OooO0O0();
    }
}
