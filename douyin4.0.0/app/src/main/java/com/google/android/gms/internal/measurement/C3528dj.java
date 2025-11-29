package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dj */
/* loaded from: classes.dex */
public final class C3528dj extends AbstractC3526dh {

    /* renamed from: d */
    private final byte[] f22085d;

    /* renamed from: e */
    private final boolean f22086e;

    /* renamed from: f */
    private int f22087f;

    /* renamed from: g */
    private int f22088g;

    /* renamed from: h */
    private int f22089h;

    /* renamed from: i */
    private int f22090i;

    /* renamed from: j */
    private int f22091j;

    /* renamed from: k */
    private int f22092k;

    private C3528dj(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.f22092k = Integer.MAX_VALUE;
        this.f22085d = bArr;
        this.f22087f = i2 + i;
        this.f22089h = i;
        this.f22090i = this.f22089h;
        this.f22086e = z;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: a */
    public final int mo20668a() throws IOException {
        if (mo20644t()) {
            this.f22091j = 0;
            return 0;
        }
        this.f22091j = m20642v();
        int i = this.f22091j;
        if ((i >>> 3) != 0) {
            return i;
        }
        throw zzfo.m19188d();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: a */
    public final void mo20667a(int i) throws zzfo {
        if (this.f22091j != i) {
            throw zzfo.m19187e();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: b */
    public final boolean mo20665b(int i) throws IOException {
        int a;
        int i2 = 0;
        switch (i & 7) {
            case 0:
                if (this.f22087f - this.f22089h >= 10) {
                    while (i2 < 10) {
                        byte[] bArr = this.f22085d;
                        int i3 = this.f22089h;
                        this.f22089h = i3 + 1;
                        if (bArr[i3] < 0) {
                            i2++;
                        }
                    }
                    throw zzfo.m19189c();
                }
                while (i2 < 10) {
                    if (m20669A() < 0) {
                        i2++;
                    }
                }
                throw zzfo.m19189c();
                return true;
            case 1:
                m20658f(8);
                return true;
            case 2:
                m20658f(m20642v());
                return true;
            case 3:
                break;
            case 4:
                return false;
            case 5:
                m20658f(4);
                return true;
            default:
                throw zzfo.m19186f();
        }
        do {
            a = mo20668a();
            if (a != 0) {
            }
            mo20667a(((i >>> 3) << 3) | 4);
            return true;
        } while (mo20665b(a));
        mo20667a(((i >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: b */
    public final double mo20666b() throws IOException {
        return Double.longBitsToDouble(m20639y());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: c */
    public final float mo20664c() throws IOException {
        return Float.intBitsToFloat(m20640x());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: d */
    public final long mo20662d() throws IOException {
        return m20641w();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: e */
    public final long mo20660e() throws IOException {
        return m20641w();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: f */
    public final int mo20659f() throws IOException {
        return m20642v();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: g */
    public final long mo20657g() throws IOException {
        return m20639y();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: h */
    public final int mo20656h() throws IOException {
        return m20640x();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: i */
    public final boolean mo20655i() throws IOException {
        return m20641w() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: j */
    public final String mo20654j() throws IOException {
        int v = m20642v();
        if (v > 0) {
            int i = this.f22087f;
            int i2 = this.f22089h;
            if (v <= i - i2) {
                String str = new String(this.f22085d, i2, v, C3558ef.f22152a);
                this.f22089h += v;
                return str;
            }
        }
        if (v == 0) {
            return "";
        }
        if (v < 0) {
            throw zzfo.m19190b();
        }
        throw zzfo.m19191a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: k */
    public final String mo20653k() throws IOException {
        int v = m20642v();
        if (v > 0) {
            int i = this.f22087f;
            int i2 = this.f22089h;
            if (v <= i - i2) {
                String b = C3640hc.m20176b(this.f22085d, i2, v);
                this.f22089h += v;
                return b;
            }
        }
        if (v == 0) {
            return "";
        }
        if (v <= 0) {
            throw zzfo.m19190b();
        }
        throw zzfo.m19191a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: l */
    public final zzdu mo20652l() throws IOException {
        byte[] bArr;
        int v = m20642v();
        if (v > 0) {
            int i = this.f22087f;
            int i2 = this.f22089h;
            if (v <= i - i2) {
                zzdu zza = zzdu.zza(this.f22085d, i2, v);
                this.f22089h += v;
                return zza;
            }
        }
        if (v == 0) {
            return zzdu.zza;
        }
        if (v > 0) {
            int i3 = this.f22087f;
            int i4 = this.f22089h;
            if (v <= i3 - i4) {
                this.f22089h = v + i4;
                bArr = Arrays.copyOfRange(this.f22085d, i4, this.f22089h);
                return zzdu.m19280a(bArr);
            }
        }
        if (v > 0) {
            throw zzfo.m19191a();
        } else if (v == 0) {
            bArr = C3558ef.f22153b;
            return zzdu.m19280a(bArr);
        } else {
            throw zzfo.m19190b();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: m */
    public final int mo20651m() throws IOException {
        return m20642v();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: n */
    public final int mo20650n() throws IOException {
        return m20642v();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: o */
    public final int mo20649o() throws IOException {
        return m20640x();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: p */
    public final long mo20648p() throws IOException {
        return m20639y();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: q */
    public final int mo20647q() throws IOException {
        return m20671e(m20642v());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: r */
    public final long mo20646r() throws IOException {
        return m20673a(m20641w());
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
        if (r2[r3] >= 0) goto L_0x006a;
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int m20642v() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.f22089h
            int r1 = r5.f22087f
            if (r1 == r0) goto L_0x006d
            byte[] r2 = r5.f22085d
            int r3 = r0 + 1
            r0 = r2[r0]
            if (r0 < 0) goto L_0x0011
            r5.f22089h = r3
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
            r5.f22089h = r1
            return r0
        L_0x006d:
            long r0 = r5.mo20645s()
            int r1 = (int) r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3528dj.m20642v():int");
    }

    /* renamed from: w */
    private final long m20641w() throws IOException {
        long j;
        int i = this.f22089h;
        int i2 = this.f22087f;
        if (i2 != i) {
            byte[] bArr = this.f22085d;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.f22089h = i3;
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
                this.f22089h = i4;
                return j;
            }
        }
        return mo20645s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: s */
    public final long mo20645s() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte A = m20669A();
            j |= (A & ByteCompanionObject.MAX_VALUE) << i;
            if ((A & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw zzfo.m19189c();
    }

    /* renamed from: x */
    private final int m20640x() throws IOException {
        int i = this.f22089h;
        if (this.f22087f - i >= 4) {
            byte[] bArr = this.f22085d;
            this.f22089h = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }
        throw zzfo.m19191a();
    }

    /* renamed from: y */
    private final long m20639y() throws IOException {
        int i = this.f22089h;
        if (this.f22087f - i >= 8) {
            byte[] bArr = this.f22085d;
            this.f22089h = i + 8;
            return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
        }
        throw zzfo.m19191a();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: c */
    public final int mo20663c(int i) throws zzfo {
        if (i >= 0) {
            int u = i + mo20643u();
            int i2 = this.f22092k;
            if (u <= i2) {
                this.f22092k = u;
                m20638z();
                return i2;
            }
            throw zzfo.m19191a();
        }
        throw zzfo.m19190b();
    }

    /* renamed from: z */
    private final void m20638z() {
        this.f22087f += this.f22088g;
        int i = this.f22087f;
        int i2 = i - this.f22090i;
        int i3 = this.f22092k;
        if (i2 > i3) {
            this.f22088g = i2 - i3;
            this.f22087f = i - this.f22088g;
            return;
        }
        this.f22088g = 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: d */
    public final void mo20661d(int i) {
        this.f22092k = i;
        m20638z();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: t */
    public final boolean mo20644t() throws IOException {
        return this.f22089h == this.f22087f;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3526dh
    /* renamed from: u */
    public final int mo20643u() {
        return this.f22089h - this.f22090i;
    }

    /* renamed from: A */
    private final byte m20669A() throws IOException {
        int i = this.f22089h;
        if (i != this.f22087f) {
            byte[] bArr = this.f22085d;
            this.f22089h = i + 1;
            return bArr[i];
        }
        throw zzfo.m19191a();
    }

    /* renamed from: f */
    private final void m20658f(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.f22087f;
            int i3 = this.f22089h;
            if (i <= i2 - i3) {
                this.f22089h = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw zzfo.m19190b();
        }
        throw zzfo.m19191a();
    }
}
