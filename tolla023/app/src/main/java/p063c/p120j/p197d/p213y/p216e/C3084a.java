package p063c.p120j.p197d.p213y.p216e;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p063c.p120j.p197d.C2957c;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2982b;

/* renamed from: c.j.d.y.e.a */
/* loaded from: classes.dex */
public final class C3084a {

    /* renamed from: a */
    private static final int[] f12803a = {0, 4, 1, 5};

    /* renamed from: b */
    private static final int[] f12804b = {6, 2, 7, 3};

    /* renamed from: c */
    private static final int[] f12805c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: d */
    private static final int[] f12806d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* renamed from: a */
    private static void m16234a(C2971q[] c2971qArr, C2971q[] c2971qArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            c2971qArr[iArr[i]] = c2971qArr2[i];
        }
    }

    /* renamed from: b */
    public static C3085b m16233b(C2957c c2957c, Map<EnumC2959e, ?> map, boolean z) {
        C2982b m16772a = c2957c.m16772a();
        List<C2971q[]> m16232c = m16232c(z, m16772a);
        if (m16232c.isEmpty()) {
            m16772a = m16772a.clone();
            m16772a.m16675k();
            m16232c = m16232c(z, m16772a);
        }
        return new C3085b(m16772a, m16232c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        if (r5 == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        r4 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        if (r4.hasNext() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        r5 = (p063c.p120j.p197d.C2971q[]) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r5[1] == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        r3 = (int) java.lang.Math.max(r3, r5[1].m16741d());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        if (r5[3] == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
        r3 = java.lang.Math.max(r3, (int) r5[3].m16741d());
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<C2971q[]> m16232c(boolean z, C2982b c2982b) {
        int m16742c;
        C2971q c2971q;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        loop0: while (true) {
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                if (i >= c2982b.m16679g()) {
                    break loop0;
                }
                C2971q[] m16229f = m16229f(c2982b, i, i2);
                if (m16229f[0] != null || m16229f[3] != null) {
                    arrayList.add(m16229f);
                    if (!z) {
                        break loop0;
                    }
                    if (m16229f[2] != null) {
                        m16742c = (int) m16229f[2].m16742c();
                        c2971q = m16229f[2];
                    } else {
                        m16742c = (int) m16229f[4].m16742c();
                        c2971q = m16229f[4];
                    }
                    i = (int) c2971q.m16741d();
                    i2 = m16742c;
                    z2 = true;
                } else {
                    break;
                }
            }
            i += 5;
        }
        return arrayList;
    }

    /* renamed from: d */
    private static int[] m16231d(C2982b c2982b, int i, int i2, int i3, boolean z, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (c2982b.m16682d(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        boolean z2 = z;
        int i6 = 0;
        int i7 = i;
        while (i < i3) {
            if (c2982b.m16682d(i, i2) != z2) {
                iArr2[i6] = iArr2[i6] + 1;
            } else {
                if (i6 != length - 1) {
                    i6++;
                } else if (m16228g(iArr2, iArr, 0.8f) < 0.42f) {
                    return new int[]{i7, i};
                } else {
                    i7 += iArr2[0] + iArr2[1];
                    int i8 = i6 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i6] = 0;
                    i6--;
                }
                iArr2[i6] = 1;
                z2 = !z2;
            }
            i++;
        }
        if (i6 != length - 1 || m16228g(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i7, i - 1};
    }

    /* renamed from: e */
    private static C2971q[] m16230e(C2982b c2982b, int i, int i2, int i3, int i4, int[] iArr) {
        boolean z;
        int i5;
        int i6;
        int i7;
        C2971q[] c2971qArr = new C2971q[4];
        int[] iArr2 = new int[iArr.length];
        int i8 = i3;
        while (true) {
            if (i8 >= i) {
                z = false;
                break;
            }
            int[] m16231d = m16231d(c2982b, i4, i8, i2, false, iArr, iArr2);
            if (m16231d != null) {
                int i9 = i8;
                int[] iArr3 = m16231d;
                int i10 = i9;
                while (true) {
                    if (i10 <= 0) {
                        i7 = i10;
                        break;
                    }
                    int i11 = i10 - 1;
                    int[] m16231d2 = m16231d(c2982b, i4, i11, i2, false, iArr, iArr2);
                    if (m16231d2 == null) {
                        i7 = i11 + 1;
                        break;
                    }
                    iArr3 = m16231d2;
                    i10 = i11;
                }
                float f = i7;
                c2971qArr[0] = new C2971q(iArr3[0], f);
                c2971qArr[1] = new C2971q(iArr3[1], f);
                i8 = i7;
                z = true;
            } else {
                i8 += 5;
            }
        }
        int i12 = i8 + 1;
        if (z) {
            int[] iArr4 = {(int) c2971qArr[0].m16742c(), (int) c2971qArr[1].m16742c()};
            int i13 = i12;
            int i14 = 0;
            while (true) {
                if (i13 >= i) {
                    i5 = i14;
                    i6 = i13;
                    break;
                }
                i5 = i14;
                i6 = i13;
                int[] m16231d3 = m16231d(c2982b, iArr4[0], i13, i2, false, iArr, iArr2);
                if (m16231d3 != null && Math.abs(iArr4[0] - m16231d3[0]) < 5 && Math.abs(iArr4[1] - m16231d3[1]) < 5) {
                    iArr4 = m16231d3;
                    i14 = 0;
                } else if (i5 > 25) {
                    break;
                } else {
                    i14 = i5 + 1;
                }
                i13 = i6 + 1;
            }
            i12 = i6 - (i5 + 1);
            float f2 = i12;
            c2971qArr[2] = new C2971q(iArr4[0], f2);
            c2971qArr[3] = new C2971q(iArr4[1], f2);
        }
        if (i12 - i8 < 10) {
            Arrays.fill(c2971qArr, (Object) null);
        }
        return c2971qArr;
    }

    /* renamed from: f */
    private static C2971q[] m16229f(C2982b c2982b, int i, int i2) {
        int m16679g = c2982b.m16679g();
        int m16676j = c2982b.m16676j();
        C2971q[] c2971qArr = new C2971q[8];
        m16234a(c2971qArr, m16230e(c2982b, m16679g, m16676j, i, i2, f12805c), f12803a);
        if (c2971qArr[4] != null) {
            i2 = (int) c2971qArr[4].m16742c();
            i = (int) c2971qArr[4].m16741d();
        }
        m16234a(c2971qArr, m16230e(c2982b, m16679g, m16676j, i, i2, f12806d), f12804b);
        return c2971qArr;
    }

    /* renamed from: g */
    private static float m16228g(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }
}
