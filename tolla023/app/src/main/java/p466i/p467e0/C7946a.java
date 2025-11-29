package p466i.p467e0;

import p426f.p440x.p442c.C7603l;
import p466i.C7933b;
import p466i.C7949f;
import p466i.C7967t;
import p466i.C7973x;

/* renamed from: i.e0.a */
/* loaded from: classes2.dex */
public final class C7946a {

    /* renamed from: a */
    private static final byte[] f31108a = C7933b.m732a("0123456789abcdef");

    /* renamed from: a */
    public static final byte[] m701a() {
        return f31108a;
    }

    /* renamed from: b */
    public static final String m700b(C7949f c7949f, long j) {
        String m669b0;
        C7603l.m1980e(c7949f, "$this$readUtf8Line");
        long j2 = 1;
        if (j > 0) {
            long j3 = j - 1;
            if (c7949f.m684I(j3) == ((byte) 13)) {
                m669b0 = c7949f.m669b0(j3);
                j2 = 2;
                c7949f.skip(j2);
                return m669b0;
            }
        }
        m669b0 = c7949f.m669b0(j);
        c7949f.skip(j2);
        return m669b0;
    }

    /* renamed from: c */
    public static final int m699c(C7949f c7949f, C7967t c7967t, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        C7973x c7973x;
        C7603l.m1980e(c7949f, "$this$selectPrefix");
        C7603l.m1980e(c7967t, "options");
        C7973x c7973x2 = c7949f.f31110a;
        if (c7973x2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = c7973x2.f31157b;
        int i5 = c7973x2.f31158c;
        int i6 = c7973x2.f31159d;
        int[] m577f = c7967t.m577f();
        C7973x c7973x3 = c7973x2;
        int i7 = 0;
        int i8 = -1;
        loop0: while (true) {
            int i9 = i7 + 1;
            int i10 = m577f[i7];
            int i11 = i9 + 1;
            int i12 = m577f[i9];
            if (i12 != -1) {
                i8 = i12;
            }
            if (c7973x3 == null) {
                break;
            }
            if (i10 >= 0) {
                i = i5 + 1;
                int i13 = bArr[i5] & 255;
                int i14 = i11 + i10;
                while (i11 != i14) {
                    if (i13 == m577f[i11]) {
                        i2 = m577f[i11 + i10];
                        if (i == i6) {
                            c7973x3 = c7973x3.f31162g;
                            C7603l.m1982c(c7973x3);
                            i = c7973x3.f31158c;
                            bArr = c7973x3.f31157b;
                            i6 = c7973x3.f31159d;
                            if (c7973x3 == c7973x2) {
                                c7973x3 = null;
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
                if ((bArr[i5] & 255) != m577f[i11]) {
                    return i8;
                }
                boolean z2 = i17 == i15;
                if (i16 == i6) {
                    C7603l.m1982c(c7973x3);
                    C7973x c7973x4 = c7973x3.f31162g;
                    C7603l.m1982c(c7973x4);
                    i4 = c7973x4.f31158c;
                    byte[] bArr2 = c7973x4.f31157b;
                    i3 = c7973x4.f31159d;
                    if (c7973x4 != c7973x2) {
                        c7973x = c7973x4;
                        bArr = bArr2;
                    } else if (!z2) {
                        break loop0;
                    } else {
                        bArr = bArr2;
                        c7973x = null;
                    }
                } else {
                    C7973x c7973x5 = c7973x3;
                    i3 = i6;
                    i4 = i16;
                    c7973x = c7973x5;
                }
                if (z2) {
                    i2 = m577f[i17];
                    i = i4;
                    i6 = i3;
                    c7973x3 = c7973x;
                    break;
                }
                i5 = i4;
                i6 = i3;
                i11 = i17;
                c7973x3 = c7973x;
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
    public static /* synthetic */ int m698d(C7949f c7949f, C7967t c7967t, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m699c(c7949f, c7967t, z);
    }
}
