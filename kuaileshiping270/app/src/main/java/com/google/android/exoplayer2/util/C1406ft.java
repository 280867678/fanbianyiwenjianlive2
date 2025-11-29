package com.google.android.exoplayer2.util;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.ft */
/* loaded from: classes5.dex */
public class C1406ft extends C1371et {
    public static final <T> T[] OooO(T[] tArr, Comparator<? super T> comparator) {
        C1907tw.OooO0o0(tArr, "$this$sortedArrayWith");
        C1907tw.OooO0o0(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        C1907tw.OooO0Oo(tArr2, "java.util.Arrays.copyOf(this, size)");
        C1371et.OooO0Oo(tArr2, comparator);
        return tArr2;
    }

    public static final <T> int OooO0o(T[] tArr, T t) {
        C1907tw.OooO0o0(tArr, "$this$indexOf");
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (C1907tw.OooO00o(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> boolean OooO0o0(T[] tArr, T t) {
        C1907tw.OooO0o0(tArr, "$this$contains");
        return OooO0o(tArr, t) >= 0;
    }

    public static final char OooO0oO(char[] cArr) {
        C1907tw.OooO0o0(cArr, "$this$single");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static final <T> T OooO0oo(T[] tArr) {
        C1907tw.OooO0o0(tArr, "$this$singleOrNull");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final <T> List<T> OooOO0(T[] tArr, Comparator<? super T> comparator) {
        C1907tw.OooO0o0(tArr, "$this$sortedWith");
        C1907tw.OooO0o0(comparator, "comparator");
        return C1371et.OooO00o(OooO(tArr, comparator));
    }

    public static final <T, C extends Collection<? super T>> C OooOO0O(T[] tArr, C c) {
        C1907tw.OooO0o0(tArr, "$this$toCollection");
        C1907tw.OooO0o0(c, "destination");
        for (T t : tArr) {
            c.add(t);
        }
        return c;
    }

    public static final <T> Set<T> OooOO0o(T[] tArr) {
        C1907tw.OooO0o0(tArr, "$this$toSet");
        int length = tArr.length;
        if (length == 0) {
            return C1299cu.OooO0O0();
        }
        if (length == 1) {
            return C1262bu.OooO00o(tArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(C2123zt.OooO00o(tArr.length));
        OooOO0O(tArr, linkedHashSet);
        return linkedHashSet;
    }
}
