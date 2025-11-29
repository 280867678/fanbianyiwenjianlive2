package com.google.android.exoplayer2.util;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.et */
/* loaded from: classes5.dex */
public class C1371et extends C1334dt {
    public static final <T> List<T> OooO00o(T[] tArr) {
        C1907tw.OooO0o0(tArr, "$this$asList");
        List<T> OooO00o = C1441gt.OooO00o(tArr);
        C1907tw.OooO0Oo(OooO00o, "ArraysUtilJVM.asList(this)");
        return OooO00o;
    }

    public static final <T> T[] OooO0O0(T[] tArr, T[] tArr2, int i, int i2, int i3) {
        C1907tw.OooO0o0(tArr, "$this$copyInto");
        C1907tw.OooO0o0(tArr2, "destination");
        System.arraycopy(tArr, i2, tArr2, i, i3 - i2);
        return tArr2;
    }

    public static /* synthetic */ Object[] OooO0OO(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        OooO0O0(objArr, objArr2, i, i2, i3);
        return objArr2;
    }

    public static final <T> void OooO0Oo(T[] tArr, Comparator<? super T> comparator) {
        C1907tw.OooO0o0(tArr, "$this$sortWith");
        C1907tw.OooO0o0(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }
}
