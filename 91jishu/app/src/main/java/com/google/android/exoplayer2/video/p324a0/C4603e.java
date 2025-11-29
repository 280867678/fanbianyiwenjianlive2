package com.google.android.exoplayer2.video.p324a0;

import com.google.android.exoplayer2.video.p324a0.C4600d;
import java.util.ArrayList;
import java.util.zip.Inflater;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.video.a0.e */
/* loaded from: classes.dex */
public final class C4603e {
    /* renamed from: a */
    public static C4600d m10926a(byte[] bArr, int i) {
        ArrayList<C4600d.C4601a> arrayList;
        C2437b0 c2437b0 = new C2437b0(bArr);
        try {
            arrayList = m10924c(c2437b0) ? m10921f(c2437b0) : m10922e(c2437b0);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        if (size == 1) {
            return new C4600d(arrayList.get(0), i);
        }
        if (size == 2) {
            return new C4600d(arrayList.get(0), arrayList.get(1), i);
        }
        return null;
    }

    /* renamed from: b */
    private static int m10925b(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    /* renamed from: c */
    private static boolean m10924c(C2437b0 c2437b0) {
        c2437b0.m17608Q(4);
        int m17594n = c2437b0.m17594n();
        c2437b0.m17609P(0);
        return m17594n == 1886547818;
    }

    /* renamed from: d */
    private static C4600d.C4601a m10923d(C2437b0 c2437b0) {
        int m17594n = c2437b0.m17594n();
        if (m17594n > 10000) {
            return null;
        }
        float[] fArr = new float[m17594n];
        for (int i = 0; i < m17594n; i++) {
            fArr[i] = c2437b0.m17595m();
        }
        int m17594n2 = c2437b0.m17594n();
        if (m17594n2 > 32000) {
            return null;
        }
        double d = 2.0d;
        double log = Math.log(2.0d);
        int ceil = (int) Math.ceil(Math.log(m17594n * 2.0d) / log);
        C2435a0 c2435a0 = new C2435a0(c2437b0.m17604d());
        int i2 = 8;
        c2435a0.m17628p(c2437b0.m17603e() * 8);
        float[] fArr2 = new float[m17594n2 * 5];
        int i3 = 5;
        int[] iArr = new int[5];
        int i4 = 0;
        int i5 = 0;
        while (i4 < m17594n2) {
            int i6 = 0;
            while (i6 < i3) {
                int m10925b = iArr[i6] + m10925b(c2435a0.m17636h(ceil));
                if (m10925b >= m17594n || m10925b < 0) {
                    return null;
                }
                fArr2[i5] = fArr[m10925b];
                iArr[i6] = m10925b;
                i6++;
                i5++;
                i3 = 5;
            }
            i4++;
            i3 = 5;
        }
        c2435a0.m17628p((c2435a0.m17639e() + 7) & (-8));
        int i7 = 32;
        int m17636h = c2435a0.m17636h(32);
        C4600d.C4602b[] c4602bArr = new C4600d.C4602b[m17636h];
        int i8 = 0;
        while (i8 < m17636h) {
            int m17636h2 = c2435a0.m17636h(i2);
            int m17636h3 = c2435a0.m17636h(i2);
            int m17636h4 = c2435a0.m17636h(i7);
            if (m17636h4 > 128000) {
                return null;
            }
            int ceil2 = (int) Math.ceil(Math.log(m17594n2 * d) / log);
            float[] fArr3 = new float[m17636h4 * 3];
            float[] fArr4 = new float[m17636h4 * 2];
            int i9 = 0;
            for (int i10 = 0; i10 < m17636h4; i10++) {
                i9 += m10925b(c2435a0.m17636h(ceil2));
                if (i9 < 0 || i9 >= m17594n2) {
                    return null;
                }
                int i11 = i10 * 3;
                int i12 = i9 * 5;
                fArr3[i11] = fArr2[i12];
                fArr3[i11 + 1] = fArr2[i12 + 1];
                fArr3[i11 + 2] = fArr2[i12 + 2];
                int i13 = i10 * 2;
                fArr4[i13] = fArr2[i12 + 3];
                fArr4[i13 + 1] = fArr2[i12 + 4];
            }
            c4602bArr[i8] = new C4600d.C4602b(m17636h2, fArr3, fArr4, m17636h3);
            i8++;
            i7 = 32;
            d = 2.0d;
            i2 = 8;
        }
        return new C4600d.C4601a(c4602bArr);
    }

    /* renamed from: e */
    private static ArrayList<C4600d.C4601a> m10922e(C2437b0 c2437b0) {
        if (c2437b0.m17621D() != 0) {
            return null;
        }
        c2437b0.m17608Q(7);
        int m17594n = c2437b0.m17594n();
        if (m17594n == 1684433976) {
            C2437b0 c2437b02 = new C2437b0();
            Inflater inflater = new Inflater(true);
            try {
                if (!C2476p0.m17376n0(c2437b0, c2437b02, inflater)) {
                    return null;
                }
                c2437b0 = c2437b02;
            } finally {
                inflater.end();
            }
        } else if (m17594n != 1918990112) {
            return null;
        }
        return m10920g(c2437b0);
    }

    /* renamed from: f */
    private static ArrayList<C4600d.C4601a> m10921f(C2437b0 c2437b0) {
        int m17594n;
        c2437b0.m17608Q(8);
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        while (m17603e < m17602f && (m17594n = c2437b0.m17594n() + m17603e) > m17603e && m17594n <= m17602f) {
            int m17594n2 = c2437b0.m17594n();
            if (m17594n2 == 2037673328 || m17594n2 == 1836279920) {
                c2437b0.m17610O(m17594n);
                return m10922e(c2437b0);
            }
            c2437b0.m17609P(m17594n);
            m17603e = m17594n;
        }
        return null;
    }

    /* renamed from: g */
    private static ArrayList<C4600d.C4601a> m10920g(C2437b0 c2437b0) {
        ArrayList<C4600d.C4601a> arrayList = new ArrayList<>();
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        while (m17603e < m17602f) {
            int m17594n = c2437b0.m17594n() + m17603e;
            if (m17594n <= m17603e || m17594n > m17602f) {
                return null;
            }
            if (c2437b0.m17594n() == 1835365224) {
                C4600d.C4601a m10923d = m10923d(c2437b0);
                if (m10923d == null) {
                    return null;
                }
                arrayList.add(m10923d);
            }
            c2437b0.m17609P(m17594n);
            m17603e = m17594n;
        }
        return arrayList;
    }
}
