package p423f.p427s;

import java.util.Arrays;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.s.g */
/* loaded from: classes2.dex */
public class C7136g extends C7134f {
    /* renamed from: b */
    public static <T> List<T> m30432b(T[] tArr) {
        C7234l.m30617e(tArr, "$this$asList");
        List<T> m30450a = C7140i.m30450a(tArr);
        C7234l.m30616d(m30450a, "ArraysUtilJVM.asList(this)");
        return m30450a;
    }

    /* renamed from: c */
    public static byte[] m30433c(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        C7234l.m30617e(bArr, "$this$copyInto");
        C7234l.m30617e(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    /* renamed from: d */
    public static /* synthetic */ byte[] m30434d(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        byte[] m30433c;
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        m30433c = m30433c(bArr, bArr2, i, i2, i3);
        return m30433c;
    }

    /* renamed from: e */
    public static byte[] m30435e(byte[] bArr, int i, int i2) {
        C7234l.m30617e(bArr, "$this$copyOfRangeImpl");
        C7132e.m30429a(i2, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i2);
        C7234l.m30616d(copyOfRange, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return copyOfRange;
    }

    /* renamed from: f */
    public static <T> void m30436f(T[] tArr, T t, int i, int i2) {
        C7234l.m30617e(tArr, "$this$fill");
        Arrays.fill(tArr, i, i2, t);
    }

    /* renamed from: g */
    public static /* synthetic */ void m30437g(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        m30436f(objArr, obj, i, i2);
    }
}
