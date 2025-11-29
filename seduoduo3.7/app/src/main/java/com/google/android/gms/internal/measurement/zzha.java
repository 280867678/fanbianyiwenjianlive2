package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzha extends zzgy {

    /* renamed from: f */
    public final byte[] f20535f;

    /* renamed from: g */
    public final boolean f20536g;

    /* renamed from: h */
    public int f20537h;

    /* renamed from: i */
    public int f20538i;

    /* renamed from: j */
    public int f20539j;

    /* renamed from: k */
    public int f20540k;

    /* renamed from: l */
    public int f20541l;

    /* renamed from: m */
    public int f20542m;

    public zzha(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.f20542m = Integer.MAX_VALUE;
        this.f20535f = bArr;
        this.f20537h = i2 + i;
        this.f20539j = i;
        this.f20540k = this.f20539j;
        this.f20536g = z;
    }

    /* renamed from: A */
    public final void m23754A() {
        this.f20537h += this.f20538i;
        int i = this.f20537h;
        int i2 = i - this.f20540k;
        int i3 = this.f20542m;
        if (i2 > i3) {
            this.f20538i = i2 - i3;
            this.f20537h = i - this.f20538i;
            return;
        }
        this.f20538i = 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: a */
    public final int mo23753a() throws IOException {
        if (mo23730s()) {
            this.f20541l = 0;
            return 0;
        }
        this.f20541l = m23726w();
        int i = this.f20541l;
        if ((i >>> 3) != 0) {
            return i;
        }
        throw zzig.m23522e();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: b */
    public final boolean mo23750b(int i) throws IOException {
        int a;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.f20537h - this.f20539j >= 10) {
                while (i3 < 10) {
                    byte[] bArr = this.f20535f;
                    int i4 = this.f20539j;
                    this.f20539j = i4 + 1;
                    if (bArr[i4] < 0) {
                        i3++;
                    }
                }
                throw zzig.m23523d();
            }
            while (i3 < 10) {
                if (m23728u() < 0) {
                    i3++;
                }
            }
            throw zzig.m23523d();
            return true;
        } else if (i2 == 1) {
            m23743f(8);
            return true;
        } else if (i2 == 2) {
            m23743f(m23726w());
            return true;
        } else if (i2 == 3) {
            do {
                a = mo23753a();
                if (a == 0) {
                    break;
                }
            } while (mo23750b(a));
            mo23752a(((i >>> 3) << 3) | 4);
            return true;
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                m23743f(4);
                return true;
            }
            throw zzig.m23520g();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: c */
    public final float mo23749c() throws IOException {
        return Float.intBitsToFloat(m23724y());
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: d */
    public final long mo23747d() throws IOException {
        return m23725x();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: e */
    public final long mo23745e() throws IOException {
        return m23725x();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: f */
    public final int mo23744f() throws IOException {
        return m23726w();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: g */
    public final long mo23742g() throws IOException {
        return m23723z();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: h */
    public final int mo23741h() throws IOException {
        return m23724y();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: i */
    public final boolean mo23740i() throws IOException {
        return m23725x() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: j */
    public final String mo23739j() throws IOException {
        int w = m23726w();
        if (w > 0) {
            int i = this.f20537h;
            int i2 = this.f20539j;
            if (w <= i - i2) {
                String str = new String(this.f20535f, i2, w, zzhx.f20664a);
                this.f20539j += w;
                return str;
            }
        }
        if (w == 0) {
            return "";
        }
        if (w < 0) {
            throw zzig.m23524c();
        }
        throw zzig.m23525b();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: k */
    public final String mo23738k() throws IOException {
        int w = m23726w();
        if (w > 0) {
            int i = this.f20537h;
            int i2 = this.f20539j;
            if (w <= i - i2) {
                String b = zzkw.m23162b(this.f20535f, i2, w);
                this.f20539j += w;
                return b;
            }
        }
        if (w == 0) {
            return "";
        }
        if (w <= 0) {
            throw zzig.m23524c();
        }
        throw zzig.m23525b();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: l */
    public final zzgm mo23737l() throws IOException {
        byte[] bArr;
        int w = m23726w();
        if (w > 0) {
            int i = this.f20537h;
            int i2 = this.f20539j;
            if (w <= i - i2) {
                zzgm a = zzgm.m23782a(this.f20535f, i2, w);
                this.f20539j += w;
                return a;
            }
        }
        if (w == 0) {
            return zzgm.f20515a;
        }
        if (w > 0) {
            int i3 = this.f20537h;
            int i4 = this.f20539j;
            if (w <= i3 - i4) {
                this.f20539j = w + i4;
                bArr = Arrays.copyOfRange(this.f20535f, i4, this.f20539j);
                return zzgm.m23783a(bArr);
            }
        }
        if (w > 0) {
            throw zzig.m23525b();
        } else if (w == 0) {
            bArr = zzhx.f20666c;
            return zzgm.m23783a(bArr);
        } else {
            throw zzig.m23524c();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: m */
    public final int mo23736m() throws IOException {
        return m23726w();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: n */
    public final int mo23735n() throws IOException {
        return m23726w();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: o */
    public final int mo23734o() throws IOException {
        return m23724y();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: p */
    public final long mo23733p() throws IOException {
        return m23723z();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: q */
    public final int mo23732q() throws IOException {
        return zzgy.m23761e(m23726w());
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: r */
    public final long mo23731r() throws IOException {
        return zzgy.m23763a(m23725x());
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: s */
    public final boolean mo23730s() throws IOException {
        return this.f20539j == this.f20537h;
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: t */
    public final int mo23729t() {
        return this.f20539j - this.f20540k;
    }

    /* renamed from: u */
    public final byte m23728u() throws IOException {
        int i = this.f20539j;
        if (i != this.f20537h) {
            byte[] bArr = this.f20535f;
            this.f20539j = i + 1;
            return bArr[i];
        }
        throw zzig.m23525b();
    }

    /* renamed from: v */
    public final long m23727v() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte u = m23728u();
            j |= (u & Byte.MAX_VALUE) << i;
            if ((u & 128) == 0) {
                return j;
            }
        }
        throw zzig.m23523d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
        if (r2[r3] >= 0) goto L32;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m23726w() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.f20539j
            int r1 = r5.f20537h
            if (r1 == r0) goto L6b
            byte[] r2 = r5.f20535f
            int r3 = r0 + 1
            r0 = r2[r0]
            if (r0 < 0) goto L11
            r5.f20539j = r3
            return r0
        L11:
            int r1 = r1 - r3
            r4 = 9
            if (r1 < r4) goto L6b
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            if (r0 >= 0) goto L22
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L68
        L22:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L2f
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L2d:
            r1 = r3
            goto L68
        L2f:
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 21
            r0 = r0 ^ r3
            if (r0 >= 0) goto L3d
            r2 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L68
        L3d:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            r4 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r4
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L68
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L68
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r2 = r2[r3]
            if (r2 < 0) goto L6b
        L68:
            r5.f20539j = r1
            return r0
        L6b:
            long r0 = r5.m23727v()
            int r1 = (int) r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzha.m23726w():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
        if (r2[r0] >= 0) goto L39;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m23725x() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 189
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzha.m23725x():long");
    }

    /* renamed from: y */
    public final int m23724y() throws IOException {
        int i = this.f20539j;
        if (this.f20537h - i >= 4) {
            byte[] bArr = this.f20535f;
            this.f20539j = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }
        throw zzig.m23525b();
    }

    /* renamed from: z */
    public final long m23723z() throws IOException {
        int i = this.f20539j;
        if (this.f20537h - i >= 8) {
            byte[] bArr = this.f20535f;
            this.f20539j = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }
        throw zzig.m23525b();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: c */
    public final int mo23748c(int i) throws zzig {
        if (i >= 0) {
            int t = i + mo23729t();
            int i2 = this.f20542m;
            if (t <= i2) {
                this.f20542m = t;
                m23754A();
                return i2;
            }
            throw zzig.m23525b();
        }
        throw zzig.m23524c();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: d */
    public final void mo23746d(int i) {
        this.f20542m = i;
        m23754A();
    }

    /* renamed from: f */
    public final void m23743f(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.f20537h;
            int i3 = this.f20539j;
            if (i <= i2 - i3) {
                this.f20539j = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw zzig.m23524c();
        }
        throw zzig.m23525b();
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: a */
    public final void mo23752a(int i) throws zzig {
        if (this.f20541l != i) {
            throw zzig.m23521f();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgy
    /* renamed from: b */
    public final double mo23751b() throws IOException {
        return Double.longBitsToDouble(m23723z());
    }
}
