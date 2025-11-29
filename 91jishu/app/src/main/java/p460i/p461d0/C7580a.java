package p460i.p461d0;

import p421f.p435x.p437c.C7261l;
import p460i.C7569b;
import p460i.C7584f;
import p460i.C7600s;
import p460i.C7606w;

/* renamed from: i.d0.a */
/* loaded from: classes2.dex */
public final class C7580a {

    /* renamed from: a */
    private static final byte[] f30246a = C7569b.m687a("0123456789abcdef");

    /* renamed from: a */
    public static final byte[] m655a() {
        return f30246a;
    }

    /* renamed from: b */
    public static final String m654b(C7584f c7584f, long j) {
        String m628Q;
        C7261l.m1863e(c7584f, "$this$readUtf8Line");
        long j2 = 1;
        if (j > 0) {
            long j3 = j - 1;
            if (c7584f.m639F(j3) == ((byte) 13)) {
                m628Q = c7584f.m628Q(j3);
                j2 = 2;
                c7584f.skip(j2);
                return m628Q;
            }
        }
        m628Q = c7584f.m628Q(j);
        c7584f.skip(j2);
        return m628Q;
    }

    /* renamed from: c */
    public static final int m653c(C7584f c7584f, C7600s c7600s, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        C7606w c7606w;
        C7261l.m1863e(c7584f, "$this$selectPrefix");
        C7261l.m1863e(c7600s, "options");
        C7606w c7606w2 = c7584f.f30248a;
        if (c7606w2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = c7606w2.f30285b;
        int i5 = c7606w2.f30286c;
        int i6 = c7606w2.f30287d;
        int[] m542f = c7600s.m542f();
        C7606w c7606w3 = c7606w2;
        int i7 = 0;
        int i8 = -1;
        loop0: while (true) {
            int i9 = i7 + 1;
            int i10 = m542f[i7];
            int i11 = i9 + 1;
            int i12 = m542f[i9];
            if (i12 != -1) {
                i8 = i12;
            }
            if (c7606w3 == null) {
                break;
            }
            if (i10 >= 0) {
                i = i5 + 1;
                int i13 = bArr[i5] & 255;
                int i14 = i11 + i10;
                while (i11 != i14) {
                    if (i13 == m542f[i11]) {
                        i2 = m542f[i11 + i10];
                        if (i == i6) {
                            c7606w3 = c7606w3.f30290g;
                            C7261l.m1865c(c7606w3);
                            i = c7606w3.f30286c;
                            bArr = c7606w3.f30285b;
                            i6 = c7606w3.f30287d;
                            if (c7606w3 == c7606w2) {
                                c7606w3 = null;
                            }
                        }
                    } else {
                        i11++;
                    }
                }
                return i8;
            }
            int i15 = i11 + (i10 * (-1));
            while (true) {
                int i16 = i5 + 1;
                int i17 = i11 + 1;
                if ((bArr[i5] & 255) != m542f[i11]) {
                    return i8;
                }
                boolean z2 = i17 == i15;
                if (i16 == i6) {
                    C7261l.m1865c(c7606w3);
                    C7606w c7606w4 = c7606w3.f30290g;
                    C7261l.m1865c(c7606w4);
                    i4 = c7606w4.f30286c;
                    byte[] bArr2 = c7606w4.f30285b;
                    i3 = c7606w4.f30287d;
                    if (c7606w4 != c7606w2) {
                        c7606w = c7606w4;
                        bArr = bArr2;
                    } else if (!z2) {
                        break loop0;
                    } else {
                        bArr = bArr2;
                        c7606w = null;
                    }
                } else {
                    C7606w c7606w5 = c7606w3;
                    i3 = i6;
                    i4 = i16;
                    c7606w = c7606w5;
                }
                if (z2) {
                    i2 = m542f[i17];
                    i = i4;
                    i6 = i3;
                    c7606w3 = c7606w;
                    break;
                }
                i5 = i4;
                i6 = i3;
                i11 = i17;
                c7606w3 = c7606w;
            }
            if (i2 >= 0) {
                return i2;
            }
            i7 = -i2;
            i5 = i;
        }
        if (!z) {
            return i8;
        }
        return -2;
    }

    /* renamed from: d */
    public static /* synthetic */ int m652d(C7584f c7584f, C7600s c7600s, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m653c(c7584f, c7600s, z);
    }
}
