package com.google.android.exoplayer2.video.p325a0;

import com.google.android.exoplayer2.video.p325a0.C4578d;
import java.util.ArrayList;
import java.util.zip.Inflater;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.video.a0.e */
/* loaded from: classes.dex */
public final class C4581e {
    /* renamed from: a */
    public static C4578d m19856a(byte[] bArr, int i) {
        ArrayList<C4578d.C4579a> arrayList;
        C2419b0 c2419b0 = new C2419b0(bArr);
        try {
            arrayList = m19858c(c2419b0) ? m19861f(c2419b0) : m19860e(c2419b0);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        if (size == 1) {
            return new C4578d(arrayList.get(0), i);
        }
        if (size == 2) {
            return new C4578d(arrayList.get(0), arrayList.get(1), i);
        }
        return null;
    }

    /* renamed from: b */
    private static int m19857b(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    /* renamed from: c */
    private static boolean m19858c(C2419b0 c2419b0) {
        c2419b0.mo8866Q(4);
        int mo8880n = c2419b0.mo8880n();
        c2419b0.mo8865P(0);
        return mo8880n == 1886547818;
    }

    /* renamed from: d */
    private static C4578d.C4579a m19859d(C2419b0 c2419b0) {
        int mo8880n = c2419b0.mo8880n();
        if (mo8880n > 10000) {
            return null;
        }
        float[] fArr = new float[mo8880n];
        for (int i = 0; i < mo8880n; i++) {
            fArr[i] = c2419b0.mo8879m();
        }
        int mo8880n2 = c2419b0.mo8880n();
        if (mo8880n2 > 32000) {
            return null;
        }
        double d = 2.0d;
        double log = Math.log(2.0d);
        int ceil = (int) Math.ceil(Math.log(mo8880n * 2.0d) / log);
        C2417a0 c2417a0 = new C2417a0(c2419b0.mo8870d());
        int i2 = 8;
        c2417a0.mo8845p(c2419b0.mo8871e() * 8);
        float[] fArr2 = new float[mo8880n2 * 5];
        int i3 = 5;
        int[] iArr = new int[5];
        int i4 = 0;
        int i5 = 0;
        while (i4 < mo8880n2) {
            int i6 = 0;
            while (i6 < i3) {
                int m19857b = iArr[i6] + m19857b(c2417a0.mo8837h(ceil));
                if (m19857b >= mo8880n || m19857b < 0) {
                    return null;
                }
                fArr2[i5] = fArr[m19857b];
                iArr[i6] = m19857b;
                i6++;
                i5++;
                i3 = 5;
            }
            i4++;
            i3 = 5;
        }
        c2417a0.mo8845p((c2417a0.mo8834e() + 7) & (-8));
        int i7 = 32;
        int mo8837h = c2417a0.mo8837h(32);
        C4578d.C4580b[] c4580bArr = new C4578d.C4580b[mo8837h];
        int i8 = 0;
        while (i8 < mo8837h) {
            int mo8837h2 = c2417a0.mo8837h(i2);
            int mo8837h3 = c2417a0.mo8837h(i2);
            int mo8837h4 = c2417a0.mo8837h(i7);
            if (mo8837h4 > 128000) {
                return null;
            }
            int ceil2 = (int) Math.ceil(Math.log(mo8880n2 * d) / log);
            float[] fArr3 = new float[mo8837h4 * 3];
            float[] fArr4 = new float[mo8837h4 * 2];
            int i9 = 0;
            for (int i10 = 0; i10 < mo8837h4; i10++) {
                i9 += m19857b(c2417a0.mo8837h(ceil2));
                if (i9 < 0 || i9 >= mo8880n2) {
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
            c4580bArr[i8] = new C4578d.C4580b(mo8837h2, fArr3, fArr4, mo8837h3);
            i8++;
            i7 = 32;
            d = 2.0d;
            i2 = 8;
        }
        return new C4578d.C4579a(c4580bArr);
    }

    /* renamed from: e */
    private static ArrayList<C4578d.C4579a> m19860e(C2419b0 c2419b0) {
        if (c2419b0.mo8853D() != 0) {
            return null;
        }
        c2419b0.mo8866Q(7);
        int mo8880n = c2419b0.mo8880n();
        if (mo8880n == 1684433976) {
            C2419b0 c2419b02 = new C2419b0();
            Inflater inflater = new Inflater(true);
            try {
                if (!C2458p0.m11973n0(c2419b0, c2419b02, inflater)) {
                    return null;
                }
                c2419b0 = c2419b02;
            } finally {
                inflater.end();
            }
        } else if (mo8880n != 1918990112) {
            return null;
        }
        return m19862g(c2419b0);
    }

    /* renamed from: f */
    private static ArrayList<C4578d.C4579a> m19861f(C2419b0 c2419b0) {
        int mo8880n;
        c2419b0.mo8866Q(8);
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        while (mo8871e < mo8872f && (mo8880n = c2419b0.mo8880n() + mo8871e) > mo8871e && mo8880n <= mo8872f) {
            int mo8880n2 = c2419b0.mo8880n();
            if (mo8880n2 == 2037673328 || mo8880n2 == 1836279920) {
                c2419b0.mo8864O(mo8880n);
                return m19860e(c2419b0);
            }
            c2419b0.mo8865P(mo8880n);
            mo8871e = mo8880n;
        }
        return null;
    }

    /* renamed from: g */
    private static ArrayList<C4578d.C4579a> m19862g(C2419b0 c2419b0) {
        ArrayList<C4578d.C4579a> arrayList = new ArrayList<>();
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        while (mo8871e < mo8872f) {
            int mo8880n = c2419b0.mo8880n() + mo8871e;
            if (mo8880n <= mo8871e || mo8880n > mo8872f) {
                return null;
            }
            if (c2419b0.mo8880n() == 1835365224) {
                C4578d.C4579a m19859d = m19859d(c2419b0);
                if (m19859d == null) {
                    return null;
                }
                arrayList.add(m19859d);
            }
            c2419b0.mo8865P(mo8880n);
            mo8871e = mo8880n;
        }
        return arrayList;
    }
}
