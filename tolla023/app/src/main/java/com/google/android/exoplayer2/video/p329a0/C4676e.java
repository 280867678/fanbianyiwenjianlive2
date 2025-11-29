package com.google.android.exoplayer2.video.p329a0;

import com.google.android.exoplayer2.video.p329a0.C4673d;
import java.util.ArrayList;
import java.util.zip.Inflater;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.video.a0.e */
/* loaded from: classes.dex */
public final class C4676e {
    /* renamed from: a */
    public static C4673d m11836a(byte[] bArr, int i) {
        ArrayList<C4673d.C4674a> arrayList;
        C2461b0 c2461b0 = new C2461b0(bArr);
        try {
            arrayList = m11834c(c2461b0) ? m11831f(c2461b0) : m11832e(c2461b0);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        if (size == 1) {
            return new C4673d(arrayList.get(0), i);
        }
        if (size == 2) {
            return new C4673d(arrayList.get(0), arrayList.get(1), i);
        }
        return null;
    }

    /* renamed from: b */
    private static int m11835b(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    /* renamed from: c */
    private static boolean m11834c(C2461b0 c2461b0) {
        c2461b0.m18615Q(4);
        int m18601n = c2461b0.m18601n();
        c2461b0.m18616P(0);
        return m18601n == 1886547818;
    }

    /* renamed from: d */
    private static C4673d.C4674a m11833d(C2461b0 c2461b0) {
        int m18601n = c2461b0.m18601n();
        if (m18601n > 10000) {
            return null;
        }
        float[] fArr = new float[m18601n];
        for (int i = 0; i < m18601n; i++) {
            fArr[i] = c2461b0.m18602m();
        }
        int m18601n2 = c2461b0.m18601n();
        if (m18601n2 > 32000) {
            return null;
        }
        double d = 2.0d;
        double log = Math.log(2.0d);
        int ceil = (int) Math.ceil(Math.log(m18601n * 2.0d) / log);
        C2459a0 c2459a0 = new C2459a0(c2461b0.m18611d());
        int i2 = 8;
        c2459a0.m18635p(c2461b0.m18610e() * 8);
        float[] fArr2 = new float[m18601n2 * 5];
        int i3 = 5;
        int[] iArr = new int[5];
        int i4 = 0;
        int i5 = 0;
        while (i4 < m18601n2) {
            int i6 = 0;
            while (i6 < i3) {
                int m11835b = iArr[i6] + m11835b(c2459a0.m18643h(ceil));
                if (m11835b >= m18601n || m11835b < 0) {
                    return null;
                }
                fArr2[i5] = fArr[m11835b];
                iArr[i6] = m11835b;
                i6++;
                i5++;
                i3 = 5;
            }
            i4++;
            i3 = 5;
        }
        c2459a0.m18635p((c2459a0.m18646e() + 7) & (-8));
        int i7 = 32;
        int m18643h = c2459a0.m18643h(32);
        C4673d.C4675b[] c4675bArr = new C4673d.C4675b[m18643h];
        int i8 = 0;
        while (i8 < m18643h) {
            int m18643h2 = c2459a0.m18643h(i2);
            int m18643h3 = c2459a0.m18643h(i2);
            int m18643h4 = c2459a0.m18643h(i7);
            if (m18643h4 > 128000) {
                return null;
            }
            int ceil2 = (int) Math.ceil(Math.log(m18601n2 * d) / log);
            float[] fArr3 = new float[m18643h4 * 3];
            float[] fArr4 = new float[m18643h4 * 2];
            int i9 = 0;
            for (int i10 = 0; i10 < m18643h4; i10++) {
                i9 += m11835b(c2459a0.m18643h(ceil2));
                if (i9 < 0 || i9 >= m18601n2) {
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
            c4675bArr[i8] = new C4673d.C4675b(m18643h2, fArr3, fArr4, m18643h3);
            i8++;
            i7 = 32;
            d = 2.0d;
            i2 = 8;
        }
        return new C4673d.C4674a(c4675bArr);
    }

    /* renamed from: e */
    private static ArrayList<C4673d.C4674a> m11832e(C2461b0 c2461b0) {
        if (c2461b0.m18628D() != 0) {
            return null;
        }
        c2461b0.m18615Q(7);
        int m18601n = c2461b0.m18601n();
        if (m18601n == 1684433976) {
            C2461b0 c2461b02 = new C2461b0();
            Inflater inflater = new Inflater(true);
            try {
                if (!C2500p0.m18383n0(c2461b0, c2461b02, inflater)) {
                    return null;
                }
                c2461b0 = c2461b02;
            } finally {
                inflater.end();
            }
        } else if (m18601n != 1918990112) {
            return null;
        }
        return m11830g(c2461b0);
    }

    /* renamed from: f */
    private static ArrayList<C4673d.C4674a> m11831f(C2461b0 c2461b0) {
        int m18601n;
        c2461b0.m18615Q(8);
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        while (m18610e < m18609f && (m18601n = c2461b0.m18601n() + m18610e) > m18610e && m18601n <= m18609f) {
            int m18601n2 = c2461b0.m18601n();
            if (m18601n2 == 2037673328 || m18601n2 == 1836279920) {
                c2461b0.m18617O(m18601n);
                return m11832e(c2461b0);
            }
            c2461b0.m18616P(m18601n);
            m18610e = m18601n;
        }
        return null;
    }

    /* renamed from: g */
    private static ArrayList<C4673d.C4674a> m11830g(C2461b0 c2461b0) {
        ArrayList<C4673d.C4674a> arrayList = new ArrayList<>();
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        while (m18610e < m18609f) {
            int m18601n = c2461b0.m18601n() + m18610e;
            if (m18601n <= m18610e || m18601n > m18609f) {
                return null;
            }
            if (c2461b0.m18601n() == 1835365224) {
                C4673d.C4674a m11833d = m11833d(c2461b0);
                if (m11833d == null) {
                    return null;
                }
                arrayList.add(m11833d);
            }
            c2461b0.m18616P(m18601n);
            m18610e = m18601n;
        }
        return arrayList;
    }
}
