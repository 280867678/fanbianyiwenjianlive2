package p462i.p463d0;

import p423f.p437x.p439c.C7234l;
import p462i.C7542b;
import p462i.C7557f;
import p462i.C7573s;
import p462i.C7579w;

/* renamed from: i.d0.a */
/* loaded from: classes2.dex */
public final class C7553a {

    /* renamed from: a */
    private static final byte[] f27397a = C7542b.m31991a("0123456789abcdef");

    /* renamed from: a */
    public static final byte[] m32039a() {
        return f27397a;
    }

    /* renamed from: b */
    public static final String m32040b(C7557f c7557f, long j) {
        String mo25985Q;
        C7234l.m30617e(c7557f, "$this$readUtf8Line");
        long j2 = 1;
        if (j > 0) {
            long j3 = j - 1;
            if (c7557f.mo25974F(j3) == ((byte) 13)) {
                mo25985Q = c7557f.mo25985Q(j3);
                j2 = 2;
                c7557f.skip(j2);
                return mo25985Q;
            }
        }
        mo25985Q = c7557f.mo25985Q(j);
        c7557f.skip(j2);
        return mo25985Q;
    }

    /* renamed from: c */
    public static final int m32041c(C7557f c7557f, C7573s c7573s, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        C7579w c7579w;
        C7234l.m30617e(c7557f, "$this$selectPrefix");
        C7234l.m30617e(c7573s, "options");
        C7579w c7579w2 = c7557f.f27399a;
        if (c7579w2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = c7579w2.f27436b;
        int i5 = c7579w2.f27437c;
        int i6 = c7579w2.f27438d;
        int[] mo26095f = c7573s.mo26095f();
        C7579w c7579w3 = c7579w2;
        int i7 = 0;
        int i8 = -1;
        loop0: while (true) {
            int i9 = i7 + 1;
            int i10 = mo26095f[i7];
            int i11 = i9 + 1;
            int i12 = mo26095f[i9];
            if (i12 != -1) {
                i8 = i12;
            }
            if (c7579w3 == null) {
                break;
            }
            if (i10 >= 0) {
                i = i5 + 1;
                int i13 = bArr[i5] & 255;
                int i14 = i11 + i10;
                while (i11 != i14) {
                    if (i13 == mo26095f[i11]) {
                        i2 = mo26095f[i11 + i10];
                        if (i == i6) {
                            c7579w3 = c7579w3.f27441g;
                            C7234l.m30615c(c7579w3);
                            i = c7579w3.f27437c;
                            bArr = c7579w3.f27436b;
                            i6 = c7579w3.f27438d;
                            if (c7579w3 == c7579w2) {
                                c7579w3 = null;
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
                if ((bArr[i5] & 255) != mo26095f[i11]) {
                    return i8;
                }
                boolean z2 = i17 == i15;
                if (i16 == i6) {
                    C7234l.m30615c(c7579w3);
                    C7579w c7579w4 = c7579w3.f27441g;
                    C7234l.m30615c(c7579w4);
                    i4 = c7579w4.f27437c;
                    byte[] bArr2 = c7579w4.f27436b;
                    i3 = c7579w4.f27438d;
                    if (c7579w4 != c7579w2) {
                        c7579w = c7579w4;
                        bArr = bArr2;
                    } else if (!z2) {
                        break loop0;
                    } else {
                        bArr = bArr2;
                        c7579w = null;
                    }
                } else {
                    C7579w c7579w5 = c7579w3;
                    i3 = i6;
                    i4 = i16;
                    c7579w = c7579w5;
                }
                if (z2) {
                    i2 = mo26095f[i17];
                    i = i4;
                    i6 = i3;
                    c7579w3 = c7579w;
                    break;
                }
                i5 = i4;
                i6 = i3;
                i11 = i17;
                c7579w3 = c7579w;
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
    public static /* synthetic */ int m32042d(C7557f c7557f, C7573s c7573s, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m32041c(c7557f, c7573s, z);
    }
}
