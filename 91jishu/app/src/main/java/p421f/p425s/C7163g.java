package p421f.p425s;

import java.util.Arrays;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.s.g */
/* loaded from: classes2.dex */
public class C7163g extends C7161f {
    /* renamed from: b */
    public static <T> List<T> m2034b(T[] tArr) {
        C7261l.m1863e(tArr, "$this$asList");
        List<T> m2016a = C7167i.m2016a(tArr);
        C7261l.m1864d(m2016a, "ArraysUtilJVM.asList(this)");
        return m2016a;
    }

    /* renamed from: c */
    public static byte[] m2033c(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        C7261l.m1863e(bArr, "$this$copyInto");
        C7261l.m1863e(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    /* renamed from: d */
    public static /* synthetic */ byte[] m2032d(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        byte[] m2033c;
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        m2033c = m2033c(bArr, bArr2, i, i2, i3);
        return m2033c;
    }

    /* renamed from: e */
    public static byte[] m2031e(byte[] bArr, int i, int i2) {
        C7261l.m1863e(bArr, "$this$copyOfRangeImpl");
        C7159e.m2037a(i2, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i2);
        C7261l.m1864d(copyOfRange, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return copyOfRange;
    }

    /* renamed from: f */
    public static <T> void m2030f(T[] tArr, T t, int i, int i2) {
        C7261l.m1863e(tArr, "$this$fill");
        Arrays.fill(tArr, i, i2, t);
    }

    /* renamed from: g */
    public static /* synthetic */ void m2029g(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        m2030f(objArr, obj, i, i2);
    }
}
