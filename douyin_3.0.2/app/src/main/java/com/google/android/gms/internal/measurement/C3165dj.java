package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dj */
/* loaded from: classes.dex */
public final class C3165dj extends AbstractC3163dh {

    /* renamed from: d */
    private final byte[] f20059d;

    /* renamed from: e */
    private final boolean f20060e;

    /* renamed from: f */
    private int f20061f;

    /* renamed from: g */
    private int f20062g;

    /* renamed from: h */
    private int f20063h;

    /* renamed from: i */
    private int f20064i;

    /* renamed from: j */
    private int f20065j;

    /* renamed from: k */
    private int f20066k;

    private C3165dj(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.f20066k = Integer.MAX_VALUE;
        this.f20059d = bArr;
        this.f20061f = i2 + i;
        this.f20063h = i;
        this.f20064i = this.f20063h;
        this.f20060e = z;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: a */
    public final int mo18083a() throws IOException {
        if (mo18059t()) {
            this.f20065j = 0;
            return 0;
        }
        this.f20065j = m18057v();
        int i = this.f20065j;
        if ((i >>> 3) != 0) {
            return i;
        }
        throw zzfo.m16603d();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: a */
    public final void mo18082a(int i) throws zzfo {
        if (this.f20065j != i) {
            throw zzfo.m16602e();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: b */
    public final boolean mo18080b(int i) throws IOException {
        int a;
        int i2 = 0;
        switch (i & 7) {
            case 0:
                if (this.f20061f - this.f20063h >= 10) {
                    while (i2 < 10) {
                        byte[] bArr = this.f20059d;
                        int i3 = this.f20063h;
                        this.f20063h = i3 + 1;
                        if (bArr[i3] < 0) {
                            i2++;
                        }
                    }
                    throw zzfo.m16604c();
                }
                while (i2 < 10) {
                    if (m18084A() < 0) {
                        i2++;
                    }
                }
                throw zzfo.m16604c();
                return true;
            case 1:
                m18073f(8);
                return true;
            case 2:
                m18073f(m18057v());
                return true;
            case 3:
                break;
            case 4:
                return false;
            case 5:
                m18073f(4);
                return true;
            default:
                throw zzfo.m16601f();
        }
        do {
            a = mo18083a();
            if (a != 0) {
            }
            mo18082a(((i >>> 3) << 3) | 4);
            return true;
        } while (mo18080b(a));
        mo18082a(((i >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: b */
    public final double mo18081b() throws IOException {
        return Double.longBitsToDouble(m18054y());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: c */
    public final float mo18079c() throws IOException {
        return Float.intBitsToFloat(m18055x());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: d */
    public final long mo18077d() throws IOException {
        return m18056w();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: e */
    public final long mo18075e() throws IOException {
        return m18056w();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: f */
    public final int mo18074f() throws IOException {
        return m18057v();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: g */
    public final long mo18072g() throws IOException {
        return m18054y();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: h */
    public final int mo18071h() throws IOException {
        return m18055x();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: i */
    public final boolean mo18070i() throws IOException {
        return m18056w() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: j */
    public final String mo18069j() throws IOException {
        int v = m18057v();
        if (v > 0) {
            int i = this.f20061f;
            int i2 = this.f20063h;
            if (v <= i - i2) {
                String str = new String(this.f20059d, i2, v, C3195ef.f20126a);
                this.f20063h += v;
                return str;
            }
        }
        if (v == 0) {
            return "";
        }
        if (v < 0) {
            throw zzfo.m16605b();
        }
        throw zzfo.m16606a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: k */
    public final String mo18068k() throws IOException {
        int v = m18057v();
        if (v > 0) {
            int i = this.f20061f;
            int i2 = this.f20063h;
            if (v <= i - i2) {
                String b = C3277hc.m17591b(this.f20059d, i2, v);
                this.f20063h += v;
                return b;
            }
        }
        if (v == 0) {
            return "";
        }
        if (v <= 0) {
            throw zzfo.m16605b();
        }
        throw zzfo.m16606a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: l */
    public final zzdu mo18067l() throws IOException {
        byte[] bArr;
        int v = m18057v();
        if (v > 0) {
            int i = this.f20061f;
            int i2 = this.f20063h;
            if (v <= i - i2) {
                zzdu zza = zzdu.zza(this.f20059d, i2, v);
                this.f20063h += v;
                return zza;
            }
        }
        if (v == 0) {
            return zzdu.zza;
        }
        if (v > 0) {
            int i3 = this.f20061f;
            int i4 = this.f20063h;
            if (v <= i3 - i4) {
                this.f20063h = v + i4;
                bArr = Arrays.copyOfRange(this.f20059d, i4, this.f20063h);
                return zzdu.m16695a(bArr);
            }
        }
        if (v > 0) {
            throw zzfo.m16606a();
        } else if (v == 0) {
            bArr = C3195ef.f20127b;
            return zzdu.m16695a(bArr);
        } else {
            throw zzfo.m16605b();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: m */
    public final int mo18066m() throws IOException {
        return m18057v();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: n */
    public final int mo18065n() throws IOException {
        return m18057v();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: o */
    public final int mo18064o() throws IOException {
        return m18055x();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: p */
    public final long mo18063p() throws IOException {
        return m18054y();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: q */
    public final int mo18062q() throws IOException {
        return m18086e(m18057v());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: r */
    public final long mo18061r() throws IOException {
        return m18088a(m18056w());
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
        if (r2[r3] >= 0) goto L_0x006a;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int m18057v() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.f20063h
            int r1 = r5.f20061f
            if (r1 == r0) goto L_0x006d
            byte[] r2 = r5.f20059d
            int r3 = r0 + 1
            r0 = r2[r0]
            if (r0 < 0) goto L_0x0011
            r5.f20063h = r3
            return r0
        L_0x0011:
            int r1 = r1 - r3
            r4 = 9
            if (r1 < r4) goto L_0x006d
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            if (r0 >= 0) goto L_0x0022
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L_0x006a
        L_0x0022:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L_0x002f
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            r1 = r3
            goto L_0x006a
        L_0x002f:
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 21
            r0 = r0 ^ r3
            if (r0 >= 0) goto L_0x003d
            r2 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L_0x006a
        L_0x003d:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            r4 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r4
            if (r1 >= 0) goto L_0x0069
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L_0x006a
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L_0x0069
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L_0x006a
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L_0x0069
            int r1 = r3 + 1
            r2 = r2[r3]
            if (r2 < 0) goto L_0x006d
            goto L_0x006a
        L_0x0069:
            r1 = r3
        L_0x006a:
            r5.f20063h = r1
            return r0
        L_0x006d:
            long r0 = r5.mo18060s()
            int r1 = (int) r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3165dj.m18057v():int");
    }

    /* renamed from: w */
    private final long m18056w() throws IOException {
        long j;
        int i = this.f20063h;
        int i2 = this.f20061f;
        if (i2 != i) {
            byte[] bArr = this.f20059d;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.f20063h = i3;
                return b;
            } else if (i2 - i3 >= 9) {
                int i4 = i3 + 1;
                int i5 = b ^ (bArr[i3] << 7);
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i4 + 1;
                    int i7 = i5 ^ (bArr[i4] << 14);
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        i4 = i6 + 1;
                        int i8 = i7 ^ (bArr[i6] << 21);
                        if (i8 < 0) {
                            j = i8 ^ (-2080896);
                        } else {
                            long j2 = i8;
                            int i9 = i4 + 1;
                            long j3 = j2 ^ (bArr[i4] << 28);
                            if (j3 >= 0) {
                                j = j3 ^ 266354560;
                                i4 = i9;
                            } else {
                                i4 = i9 + 1;
                                long j4 = j3 ^ (bArr[i9] << 35);
                                if (j4 < 0) {
                                    j = j4 ^ (-34093383808L);
                                } else {
                                    int i10 = i4 + 1;
                                    long j5 = j4 ^ (bArr[i4] << 42);
                                    if (j5 >= 0) {
                                        j = j5 ^ 4363953127296L;
                                        i4 = i10;
                                    } else {
                                        i4 = i10 + 1;
                                        long j6 = j5 ^ (bArr[i10] << 49);
                                        if (j6 < 0) {
                                            j = j6 ^ (-558586000294016L);
                                        } else {
                                            int i11 = i4 + 1;
                                            long j7 = (j6 ^ (bArr[i4] << 56)) ^ 71499008037633920L;
                                            if (j7 < 0) {
                                                i4 = i11 + 1;
                                                if (bArr[i11] >= 0) {
                                                    j = j7;
                                                }
                                            } else {
                                                i4 = i11;
                                                j = j7;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                this.f20063h = i4;
                return j;
            }
        }
        return mo18060s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: s */
    public final long mo18060s() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte A = m18084A();
            j |= (A & ByteCompanionObject.MAX_VALUE) << i;
            if ((A & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw zzfo.m16604c();
    }

    /* renamed from: x */
    private final int m18055x() throws IOException {
        int i = this.f20063h;
        if (this.f20061f - i >= 4) {
            byte[] bArr = this.f20059d;
            this.f20063h = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }
        throw zzfo.m16606a();
    }

    /* renamed from: y */
    private final long m18054y() throws IOException {
        int i = this.f20063h;
        if (this.f20061f - i >= 8) {
            byte[] bArr = this.f20059d;
            this.f20063h = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }
        throw zzfo.m16606a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: c */
    public final int mo18078c(int i) throws zzfo {
        if (i >= 0) {
            int u = i + mo18058u();
            int i2 = this.f20066k;
            if (u <= i2) {
                this.f20066k = u;
                m18053z();
                return i2;
            }
            throw zzfo.m16606a();
        }
        throw zzfo.m16605b();
    }

    /* renamed from: z */
    private final void m18053z() {
        this.f20061f += this.f20062g;
        int i = this.f20061f;
        int i2 = i - this.f20064i;
        int i3 = this.f20066k;
        if (i2 > i3) {
            this.f20062g = i2 - i3;
            this.f20061f = i - this.f20062g;
            return;
        }
        this.f20062g = 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: d */
    public final void mo18076d(int i) {
        this.f20066k = i;
        m18053z();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: t */
    public final boolean mo18059t() throws IOException {
        return this.f20063h == this.f20061f;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3163dh
    /* renamed from: u */
    public final int mo18058u() {
        return this.f20063h - this.f20064i;
    }

    /* renamed from: A */
    private final byte m18084A() throws IOException {
        int i = this.f20063h;
        if (i != this.f20061f) {
            byte[] bArr = this.f20059d;
            this.f20063h = i + 1;
            return bArr[i];
        }
        throw zzfo.m16606a();
    }

    /* renamed from: f */
    private final void m18073f(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.f20061f;
            int i3 = this.f20063h;
            if (i <= i2 - i3) {
                this.f20063h = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw zzfo.m16605b();
        }
        throw zzfo.m16606a();
    }
}
