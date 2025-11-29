package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.jt */
/* loaded from: classes5.dex */
public class C1546jt extends C1510it {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> OooO(List<? extends T> list) {
        C1907tw.OooO0o0(list, "$this$optimizeReadOnlyList");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : C1510it.OooO0O0(list.get(0));
        }
        return OooO0o0();
    }

    public static final <T> ArrayList<T> OooO0Oo(T... tArr) {
        C1907tw.OooO0o0(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new C1261bt(tArr, true));
    }

    public static final <T> int OooO0o(List<? extends T> list) {
        C1907tw.OooO0o0(list, "$this$lastIndex");
        return list.size() - 1;
    }

    public static final <T> List<T> OooO0o0() {
        return C1904tt.OooO0Oo;
    }

    public static final <T> List<T> OooO0oO(T... tArr) {
        C1907tw.OooO0o0(tArr, "elements");
        return tArr.length > 0 ? C1371et.OooO00o(tArr) : OooO0o0();
    }

    public static final <T> List<T> OooO0oo(T... tArr) {
        C1907tw.OooO0o0(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new C1261bt(tArr, true));
    }

    public static final void OooOO0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
