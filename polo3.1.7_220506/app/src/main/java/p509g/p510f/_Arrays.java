package p509g.p510f;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p509g.p514i.p516b.Intrinsics;
import p509g.p518j.C6248j;

/* renamed from: g.f.e */
/* loaded from: classes2.dex */
public class _Arrays extends _ArraysJvm {
    /* renamed from: a */
    public static final boolean m423a(byte[] bArr, byte b) {
        Intrinsics.m373b(bArr, "$this$contains");
        return m419b(bArr, b) >= 0;
    }

    /* renamed from: b */
    public static final int m419b(byte[] bArr, byte b) {
        Intrinsics.m373b(bArr, "$this$indexOf");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (b == bArr[i]) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m417c(byte[] bArr, byte b) {
        Intrinsics.m373b(bArr, "$this$lastIndexOf");
        for (int length = bArr.length - 1; length >= 0; length--) {
            if (b == bArr[length]) {
                return length;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static final char m421a(char[] cArr) {
        Intrinsics.m373b(cArr, "$this$single");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    /* renamed from: b */
    public static final <T> T m418b(T[] tArr) {
        Intrinsics.m373b(tArr, "$this$singleOrNull");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    /* renamed from: c */
    public static final <T> Set<T> m416c(T[] tArr) {
        Intrinsics.m373b(tArr, "$this$toSet");
        int length = tArr.length;
        if (length == 0) {
            return Sets.m395a();
        }
        if (length == 1) {
            return SetsJVM.m396a(tArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(Maps.m397a(tArr.length));
        m420a(tArr, linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: a */
    public static final List<Byte> m422a(byte[] bArr, C6248j jVar) {
        Intrinsics.m373b(bArr, "$this$slice");
        Intrinsics.m373b(jVar, "indices");
        return jVar.isEmpty() ? Collections.m413a() : _ArraysJvm.m429a(_ArraysJvm.m428a(bArr, jVar.m358e().intValue(), jVar.m359d().intValue() + 1));
    }

    /* renamed from: a */
    public static final <T, C extends Collection<? super T>> C m420a(T[] tArr, C c) {
        Intrinsics.m373b(tArr, "$this$toCollection");
        Intrinsics.m373b(c, "destination");
        for (T t : tArr) {
            c.add(t);
        }
        return c;
    }
}
