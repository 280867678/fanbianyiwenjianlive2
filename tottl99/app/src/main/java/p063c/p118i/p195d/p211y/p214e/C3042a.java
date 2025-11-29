package p063c.p118i.p195d.p211y.p214e;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p063c.p118i.p195d.C2915c;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2940b;

/* renamed from: c.i.d.y.e.a */
/* loaded from: classes.dex */
public final class C3042a {

    /* renamed from: a */
    private static final int[] f12769a = {0, 4, 1, 5};

    /* renamed from: b */
    private static final int[] f12770b = {6, 2, 7, 3};

    /* renamed from: c */
    private static final int[] f12771c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: d */
    private static final int[] f12772d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* renamed from: a */
    private static void m14532a(C2929q[] c2929qArr, C2929q[] c2929qArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            c2929qArr[iArr[i]] = c2929qArr2[i];
        }
    }

    /* renamed from: b */
    public static C3043b m14533b(C2915c c2915c, Map<EnumC2917e, ?> map, boolean z) {
        C2940b mo10121a = c2915c.mo10121a();
        List<C2929q[]> m14534c = m14534c(z, mo10121a);
        if (m14534c.isEmpty()) {
            mo10121a = mo10121a.clone();
            mo10121a.mo10198k();
            m14534c = m14534c(z, mo10121a);
        }
        return new C3043b(mo10121a, m14534c);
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
        r5 = (p063c.p118i.p195d.C2929q[]) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r5[1] == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        r3 = (int) java.lang.Math.max(r3, r5[1].mo10151d());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        if (r5[3] == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
        r3 = java.lang.Math.max(r3, (int) r5[3].mo10151d());
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<C2929q[]> m14534c(boolean z, C2940b c2940b) {
        int mo10150c;
        C2929q c2929q;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        loop0: while (true) {
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                if (i >= c2940b.mo10193g()) {
                    break loop0;
                }
                C2929q[] m14537f = m14537f(c2940b, i, i2);
                if (m14537f[0] != null || m14537f[3] != null) {
                    arrayList.add(m14537f);
                    if (!z) {
                        break loop0;
                    }
                    if (m14537f[2] != null) {
                        mo10150c = (int) m14537f[2].mo10150c();
                        c2929q = m14537f[2];
                    } else {
                        mo10150c = (int) m14537f[4].mo10150c();
                        c2929q = m14537f[4];
                    }
                    i = (int) c2929q.mo10151d();
                    i2 = mo10150c;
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
    private static int[] m14535d(C2940b c2940b, int i, int i2, int i3, boolean z, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (c2940b.mo10189d(i, i2) && i > 0) {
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
            if (c2940b.mo10189d(i, i2) != z2) {
                iArr2[i6] = iArr2[i6] + 1;
            } else {
                if (i6 != length - 1) {
                    i6++;
                } else if (m14538g(iArr2, iArr, 0.8f) < 0.42f) {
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
        if (i6 != length - 1 || m14538g(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i7, i - 1};
    }

    /* renamed from: e */
    private static C2929q[] m14536e(C2940b c2940b, int i, int i2, int i3, int i4, int[] iArr) {
        boolean z;
        int i5;
        int i6;
        int i7;
        C2929q[] c2929qArr = new C2929q[4];
        int[] iArr2 = new int[iArr.length];
        int i8 = i3;
        while (true) {
            if (i8 >= i) {
                z = false;
                break;
            }
            int[] m14535d = m14535d(c2940b, i4, i8, i2, false, iArr, iArr2);
            if (m14535d != null) {
                int i9 = i8;
                int[] iArr3 = m14535d;
                int i10 = i9;
                while (true) {
                    if (i10 <= 0) {
                        i7 = i10;
                        break;
                    }
                    int i11 = i10 - 1;
                    int[] m14535d2 = m14535d(c2940b, i4, i11, i2, false, iArr, iArr2);
                    if (m14535d2 == null) {
                        i7 = i11 + 1;
                        break;
                    }
                    iArr3 = m14535d2;
                    i10 = i11;
                }
                float f = i7;
                c2929qArr[0] = new C2929q(iArr3[0], f);
                c2929qArr[1] = new C2929q(iArr3[1], f);
                i8 = i7;
                z = true;
            } else {
                i8 += 5;
            }
        }
        int i12 = i8 + 1;
        if (z) {
            int[] iArr4 = {(int) c2929qArr[0].mo10150c(), (int) c2929qArr[1].mo10150c()};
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
                int[] m14535d3 = m14535d(c2940b, iArr4[0], i13, i2, false, iArr, iArr2);
                if (m14535d3 != null && Math.abs(iArr4[0] - m14535d3[0]) < 5 && Math.abs(iArr4[1] - m14535d3[1]) < 5) {
                    iArr4 = m14535d3;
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
            c2929qArr[2] = new C2929q(iArr4[0], f2);
            c2929qArr[3] = new C2929q(iArr4[1], f2);
        }
        if (i12 - i8 < 10) {
            Arrays.fill(c2929qArr, (Object) null);
        }
        return c2929qArr;
    }

    /* renamed from: f */
    private static C2929q[] m14537f(C2940b c2940b, int i, int i2) {
        int mo10193g = c2940b.mo10193g();
        int mo10197j = c2940b.mo10197j();
        C2929q[] c2929qArr = new C2929q[8];
        m14532a(c2929qArr, m14536e(c2940b, mo10193g, mo10197j, i, i2, f12771c), f12769a);
        if (c2929qArr[4] != null) {
            i2 = (int) c2929qArr[4].mo10150c();
            i = (int) c2929qArr[4].mo10151d();
        }
        m14532a(c2929qArr, m14536e(c2940b, mo10193g, mo10197j, i, i2, f12772d), f12770b);
        return c2929qArr;
    }

    /* renamed from: g */
    private static float m14538g(int[] iArr, int[] iArr2, float f) {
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
