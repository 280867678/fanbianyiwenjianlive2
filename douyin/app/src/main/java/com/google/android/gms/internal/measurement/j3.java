package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class j3 extends h3 {
    private final byte[] f;
    private final boolean g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;

    private j3(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.m = Integer.MAX_VALUE;
        this.f = bArr;
        this.h = i2 + i;
        this.j = i;
        this.k = this.j;
        this.g = z;
    }

    private final void A() {
        this.h += this.i;
        int i = this.h;
        int i2 = i - this.k;
        int i3 = this.m;
        if (i2 > i3) {
            this.i = i2 - i3;
            this.h = i - this.i;
            return;
        }
        this.i = 0;
    }

    private final byte v() throws IOException {
        int i = this.j;
        if (i != this.h) {
            byte[] bArr = this.f;
            this.j = i + 1;
            return bArr[i];
        }
        throw zzfo.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
        if (r2[r3] >= 0) goto L_0x0068;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int w() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.j
            int r1 = r5.h
            if (r1 == r0) goto L_0x006b
            byte[] r2 = r5.f
            int r3 = r0 + 1
            r0 = r2[r0]
            if (r0 < 0) goto L_0x0011
            r5.j = r3
            return r0
        L_0x0011:
            int r1 = r1 - r3
            r4 = 9
            if (r1 < r4) goto L_0x006b
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            if (r0 >= 0) goto L_0x0022
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L_0x0068
        L_0x0022:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L_0x002f
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L_0x002d:
            r1 = r3
            goto L_0x0068
        L_0x002f:
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 21
            r0 = r0 ^ r3
            if (r0 >= 0) goto L_0x003d
            r2 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L_0x0068
        L_0x003d:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            r4 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r4
            if (r1 >= 0) goto L_0x002d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L_0x0068
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L_0x002d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L_0x0068
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L_0x002d
            int r1 = r3 + 1
            r2 = r2[r3]
            if (r2 < 0) goto L_0x006b
        L_0x0068:
            r5.j = r1
            return r0
        L_0x006b:
            long r0 = r5.s()
            int r1 = (int) r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.j3.w():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
        if (r2[r0] >= 0) goto L_0x00b4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final long x() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 189
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.j3.x():long");
    }

    private final int y() throws IOException {
        int i = this.j;
        if (this.h - i >= 4) {
            byte[] bArr = this.f;
            this.j = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }
        throw zzfo.a();
    }

    private final long z() throws IOException {
        int i = this.j;
        if (this.h - i >= 8) {
            byte[] bArr = this.f;
            this.j = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }
        throw zzfo.a();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final int a() throws IOException {
        if (t()) {
            this.l = 0;
            return 0;
        }
        this.l = w();
        int i = this.l;
        if ((i >>> 3) != 0) {
            return i;
        }
        throw zzfo.d();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final boolean b(int i) throws IOException {
        int a2;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.h - this.j >= 10) {
                while (i3 < 10) {
                    byte[] bArr = this.f;
                    int i4 = this.j;
                    this.j = i4 + 1;
                    if (bArr[i4] < 0) {
                        i3++;
                    }
                }
                throw zzfo.c();
            }
            while (i3 < 10) {
                if (v() < 0) {
                    i3++;
                }
            }
            throw zzfo.c();
            return true;
        } else if (i2 == 1) {
            f(8);
            return true;
        } else if (i2 == 2) {
            f(w());
            return true;
        } else if (i2 == 3) {
            do {
                a2 = a();
                if (a2 == 0) {
                    break;
                }
            } while (b(a2));
            a(((i >>> 3) << 3) | 4);
            return true;
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                f(4);
                return true;
            }
            throw zzfo.f();
        }
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final float c() throws IOException {
        return Float.intBitsToFloat(y());
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final long d() throws IOException {
        return x();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final long e() throws IOException {
        return x();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final int f() throws IOException {
        return w();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final long g() throws IOException {
        return z();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final int h() throws IOException {
        return y();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final boolean i() throws IOException {
        return x() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final String j() throws IOException {
        int w = w();
        if (w > 0) {
            int i = this.h;
            int i2 = this.j;
            if (w <= i - i2) {
                String str = new String(this.f, i2, w, f4.f6199a);
                this.j += w;
                return str;
            }
        }
        if (w == 0) {
            return "";
        }
        if (w < 0) {
            throw zzfo.b();
        }
        throw zzfo.a();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final String k() throws IOException {
        int w = w();
        if (w > 0) {
            int i = this.h;
            int i2 = this.j;
            if (w <= i - i2) {
                String b2 = c7.b(this.f, i2, w);
                this.j += w;
                return b2;
            }
        }
        if (w == 0) {
            return "";
        }
        if (w <= 0) {
            throw zzfo.b();
        }
        throw zzfo.a();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final zzdu l() throws IOException {
        byte[] bArr;
        int w = w();
        if (w > 0) {
            int i = this.h;
            int i2 = this.j;
            if (w <= i - i2) {
                zzdu zza = zzdu.zza(this.f, i2, w);
                this.j += w;
                return zza;
            }
        }
        if (w == 0) {
            return zzdu.zza;
        }
        if (w > 0) {
            int i3 = this.h;
            int i4 = this.j;
            if (w <= i3 - i4) {
                this.j = w + i4;
                bArr = Arrays.copyOfRange(this.f, i4, this.j);
                return zzdu.a(bArr);
            }
        }
        if (w > 0) {
            throw zzfo.a();
        } else if (w == 0) {
            bArr = f4.f6201c;
            return zzdu.a(bArr);
        } else {
            throw zzfo.b();
        }
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final int m() throws IOException {
        return w();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final int n() throws IOException {
        return w();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final int o() throws IOException {
        return y();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final long p() throws IOException {
        return z();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final int q() throws IOException {
        return h3.e(w());
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final long r() throws IOException {
        return h3.a(x());
    }

    @Override // com.google.android.gms.internal.measurement.h3
    final long s() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte v = v();
            j |= (v & ByteCompanionObject.MAX_VALUE) << i;
            if ((v & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw zzfo.c();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final boolean t() throws IOException {
        return this.j == this.h;
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final int u() {
        return this.j - this.k;
    }

    private final void f(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.h;
            int i3 = this.j;
            if (i <= i2 - i3) {
                this.j = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw zzfo.b();
        }
        throw zzfo.a();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final int c(int i) throws zzfo {
        if (i >= 0) {
            int u = i + u();
            int i2 = this.m;
            if (u <= i2) {
                this.m = u;
                A();
                return i2;
            }
            throw zzfo.a();
        }
        throw zzfo.b();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final void d(int i) {
        this.m = i;
        A();
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final void a(int i) throws zzfo {
        if (this.l != i) {
            throw zzfo.e();
        }
    }

    @Override // com.google.android.gms.internal.measurement.h3
    public final double b() throws IOException {
        return Double.longBitsToDouble(z());
    }
}
