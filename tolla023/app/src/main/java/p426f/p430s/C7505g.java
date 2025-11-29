package p426f.p430s;

import java.util.Arrays;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.s.g */
/* loaded from: classes2.dex */
public class C7505g extends C7503f {
    /* renamed from: b */
    public static <T> List<T> m2158b(T[] tArr) {
        C7603l.m1980e(tArr, "$this$asList");
        List<T> m2139a = C7509i.m2139a(tArr);
        C7603l.m1981d(m2139a, "ArraysUtilJVM.asList(this)");
        return m2139a;
    }

    /* renamed from: c */
    public static byte[] m2157c(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        C7603l.m1980e(bArr, "$this$copyInto");
        C7603l.m1980e(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    /* renamed from: d */
    public static /* synthetic */ byte[] m2156d(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        byte[] m2157c;
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        m2157c = m2157c(bArr, bArr2, i, i2, i3);
        return m2157c;
    }

    /* renamed from: e */
    public static byte[] m2155e(byte[] bArr, int i, int i2) {
        C7603l.m1980e(bArr, "$this$copyOfRangeImpl");
        C7501e.m2161a(i2, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i2);
        C7603l.m1981d(copyOfRange, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return copyOfRange;
    }

    /* renamed from: f */
    public static <T> void m2154f(T[] tArr, T t, int i, int i2) {
        C7603l.m1980e(tArr, "$this$fill");
        Arrays.fill(tArr, i, i2, t);
    }

    /* renamed from: g */
    public static /* synthetic */ void m2153g(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        m2154f(objArr, obj, i, i2);
    }

    /* renamed from: h */
    public static final <T> void m2152h(T[] tArr) {
        C7603l.m1980e(tArr, "$this$sort");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }
}
