package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.coroutines.scheduling.C6359n;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public abstract class zzen extends AbstractC3150cv {

    /* renamed from: b */
    private static final Logger f20535b = Logger.getLogger(zzen.class.getName());

    /* renamed from: c */
    private static final boolean f20536c = C3269gz.m17654a();

    /* renamed from: a */
    C3171dp f20537a;

    /* renamed from: a */
    public static zzen m16682a(byte[] bArr) {
        return new C3469a(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public static int m16680b(double d) {
        return 8;
    }

    /* renamed from: b */
    public static int m16679b(float f) {
        return 4;
    }

    /* renamed from: b */
    public static int m16666b(boolean z) {
        return 1;
    }

    /* renamed from: e */
    public static int m16653e(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            i = 6;
            j >>>= 28;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    /* renamed from: g */
    public static int m16648g(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* renamed from: g */
    public static int m16645g(long j) {
        return 8;
    }

    /* renamed from: h */
    public static int m16641h(long j) {
        return 8;
    }

    /* renamed from: i */
    public static int m16640i(int i) {
        return 4;
    }

    /* renamed from: i */
    private static long m16638i(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: j */
    public static int m16637j(int i) {
        return 4;
    }

    /* renamed from: m */
    private static int m16632m(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: a */
    public abstract int mo16631a();

    /* renamed from: a */
    public abstract void mo16630a(byte b) throws IOException;

    /* renamed from: a */
    public abstract void mo16629a(int i) throws IOException;

    /* renamed from: a */
    public abstract void mo16628a(int i, int i2) throws IOException;

    /* renamed from: a */
    public abstract void mo16627a(int i, long j) throws IOException;

    /* renamed from: a */
    public abstract void mo16626a(int i, AbstractC3228fl flVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo16625a(int i, AbstractC3228fl flVar, AbstractC3245gb gbVar) throws IOException;

    /* renamed from: a */
    public abstract void mo16624a(int i, zzdu zzduVar) throws IOException;

    /* renamed from: a */
    public abstract void mo16623a(int i, String str) throws IOException;

    /* renamed from: a */
    public abstract void mo16622a(int i, boolean z) throws IOException;

    /* renamed from: a */
    public abstract void mo16621a(long j) throws IOException;

    /* renamed from: a */
    public abstract void mo16620a(AbstractC3228fl flVar) throws IOException;

    /* renamed from: a */
    public abstract void mo16619a(zzdu zzduVar) throws IOException;

    /* renamed from: a */
    public abstract void mo16618a(String str) throws IOException;

    /* renamed from: b */
    public abstract void mo16616b(int i) throws IOException;

    /* renamed from: b */
    public abstract void mo16615b(int i, int i2) throws IOException;

    /* renamed from: b */
    public abstract void mo16614b(int i, zzdu zzduVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo16613b(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: c */
    public abstract void mo16612c(int i, int i2) throws IOException;

    /* renamed from: c */
    public abstract void mo16611c(int i, long j) throws IOException;

    /* renamed from: c */
    public abstract void mo16610c(long j) throws IOException;

    /* renamed from: d */
    public abstract void mo16608d(int i) throws IOException;

    /* renamed from: e */
    public abstract void mo16607e(int i, int i2) throws IOException;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* loaded from: classes.dex */
    public static class zza extends IOException {
        zza() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        zza(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        zza(java.lang.String r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                java.lang.String r0 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
                java.lang.String r0 = java.lang.String.valueOf(r0)
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r1 = r3.length()
                if (r1 == 0) goto L_0x0015
                java.lang.String r3 = r0.concat(r3)
                goto L_0x001a
            L_0x0015:
                java.lang.String r3 = new java.lang.String
                r3.<init>(r0)
            L_0x001a:
                r2.<init>(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzen.zza.<init>(java.lang.String, java.lang.Throwable):void");
        }
    }

    private zzen() {
    }

    /* renamed from: d */
    public final void m16659d(int i, int i2) throws IOException {
        mo16612c(i, m16632m(i2));
    }

    /* renamed from: b */
    public final void m16676b(int i, long j) throws IOException {
        mo16627a(i, m16638i(j));
    }

    /* renamed from: a */
    public final void m16688a(int i, float f) throws IOException {
        mo16607e(i, Float.floatToRawIntBits(f));
    }

    /* renamed from: a */
    public final void m16689a(int i, double d) throws IOException {
        mo16611c(i, Double.doubleToRawLongBits(d));
    }

    /* renamed from: c */
    public final void m16663c(int i) throws IOException {
        mo16616b(m16632m(i));
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzen$a */
    /* loaded from: classes.dex */
    static class C3469a extends zzen {

        /* renamed from: b */
        private final byte[] f20538b;

        /* renamed from: c */
        private final int f20539c;

        /* renamed from: d */
        private final int f20540d;

        /* renamed from: e */
        private int f20541e;

        C3469a(byte[] bArr, int i, int i2) {
            super();
            if (bArr != null) {
                int i3 = i2 + 0;
                if ((i2 | 0 | (bArr.length - i3)) >= 0) {
                    this.f20538b = bArr;
                    this.f20539c = 0;
                    this.f20541e = 0;
                    this.f20540d = i3;
                    return;
                }
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            throw new NullPointerException("buffer");
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16628a(int i, int i2) throws IOException {
            mo16616b((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: b */
        public final void mo16615b(int i, int i2) throws IOException {
            mo16628a(i, 0);
            mo16629a(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: c */
        public final void mo16612c(int i, int i2) throws IOException {
            mo16628a(i, 0);
            mo16616b(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: e */
        public final void mo16607e(int i, int i2) throws IOException {
            mo16628a(i, 5);
            mo16608d(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16627a(int i, long j) throws IOException {
            mo16628a(i, 0);
            mo16621a(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: c */
        public final void mo16611c(int i, long j) throws IOException {
            mo16628a(i, 1);
            mo16610c(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16622a(int i, boolean z) throws IOException {
            mo16628a(i, 0);
            mo16630a(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16623a(int i, String str) throws IOException {
            mo16628a(i, 2);
            mo16618a(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16624a(int i, zzdu zzduVar) throws IOException {
            mo16628a(i, 2);
            mo16619a(zzduVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16619a(zzdu zzduVar) throws IOException {
            mo16616b(zzduVar.zza());
            zzduVar.mo16697a(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: b */
        public final void mo16613b(byte[] bArr, int i, int i2) throws IOException {
            mo16616b(i2);
            m16609c(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        final void mo16625a(int i, AbstractC3228fl flVar, AbstractC3245gb gbVar) throws IOException {
            mo16628a(i, 2);
            AbstractC3141cm cmVar = (AbstractC3141cm) flVar;
            int ai = cmVar.mo17990ai();
            if (ai == -1) {
                ai = gbVar.mo17821b(cmVar);
                cmVar.mo17984c(ai);
            }
            mo16616b(ai);
            gbVar.mo17824a((AbstractC3245gb) flVar, (AbstractC3289ho) this.f20537a);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16626a(int i, AbstractC3228fl flVar) throws IOException {
            mo16628a(1, 3);
            mo16612c(2, i);
            mo16628a(3, 2);
            mo16620a(flVar);
            mo16628a(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: b */
        public final void mo16614b(int i, zzdu zzduVar) throws IOException {
            mo16628a(1, 3);
            mo16612c(2, i);
            mo16624a(3, zzduVar);
            mo16628a(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16620a(AbstractC3228fl flVar) throws IOException {
            mo16616b(flVar.mo17896am());
            flVar.mo17898a(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16630a(byte b) throws IOException {
            try {
                byte[] bArr = this.f20538b;
                int i = this.f20541e;
                this.f20541e = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20541e), Integer.valueOf(this.f20540d), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16629a(int i) throws IOException {
            if (i >= 0) {
                mo16616b(i);
            } else {
                mo16621a(i);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: b */
        public final void mo16616b(int i) throws IOException {
            if (!zzen.f20536c || C3147cs.m18099a() || mo16631a() < 5) {
                while ((i & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f20538b;
                        int i2 = this.f20541e;
                        this.f20541e = i2 + 1;
                        bArr[i2] = (byte) ((i & C6359n.f32699c) | 128);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20541e), Integer.valueOf(this.f20540d), 1), e);
                    }
                }
                byte[] bArr2 = this.f20538b;
                int i3 = this.f20541e;
                this.f20541e = i3 + 1;
                bArr2[i3] = (byte) i;
            } else if ((i & (-128)) == 0) {
                byte[] bArr3 = this.f20538b;
                int i4 = this.f20541e;
                this.f20541e = i4 + 1;
                C3269gz.m17642a(bArr3, i4, (byte) i);
            } else {
                byte[] bArr4 = this.f20538b;
                int i5 = this.f20541e;
                this.f20541e = i5 + 1;
                C3269gz.m17642a(bArr4, i5, (byte) (i | 128));
                int i6 = i >>> 7;
                if ((i6 & (-128)) == 0) {
                    byte[] bArr5 = this.f20538b;
                    int i7 = this.f20541e;
                    this.f20541e = i7 + 1;
                    C3269gz.m17642a(bArr5, i7, (byte) i6);
                    return;
                }
                byte[] bArr6 = this.f20538b;
                int i8 = this.f20541e;
                this.f20541e = i8 + 1;
                C3269gz.m17642a(bArr6, i8, (byte) (i6 | 128));
                int i9 = i6 >>> 7;
                if ((i9 & (-128)) == 0) {
                    byte[] bArr7 = this.f20538b;
                    int i10 = this.f20541e;
                    this.f20541e = i10 + 1;
                    C3269gz.m17642a(bArr7, i10, (byte) i9);
                    return;
                }
                byte[] bArr8 = this.f20538b;
                int i11 = this.f20541e;
                this.f20541e = i11 + 1;
                C3269gz.m17642a(bArr8, i11, (byte) (i9 | 128));
                int i12 = i9 >>> 7;
                if ((i12 & (-128)) == 0) {
                    byte[] bArr9 = this.f20538b;
                    int i13 = this.f20541e;
                    this.f20541e = i13 + 1;
                    C3269gz.m17642a(bArr9, i13, (byte) i12);
                    return;
                }
                byte[] bArr10 = this.f20538b;
                int i14 = this.f20541e;
                this.f20541e = i14 + 1;
                C3269gz.m17642a(bArr10, i14, (byte) (i12 | 128));
                byte[] bArr11 = this.f20538b;
                int i15 = this.f20541e;
                this.f20541e = i15 + 1;
                C3269gz.m17642a(bArr11, i15, (byte) (i12 >>> 7));
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: d */
        public final void mo16608d(int i) throws IOException {
            try {
                byte[] bArr = this.f20538b;
                int i2 = this.f20541e;
                this.f20541e = i2 + 1;
                bArr[i2] = (byte) i;
                byte[] bArr2 = this.f20538b;
                int i3 = this.f20541e;
                this.f20541e = i3 + 1;
                bArr2[i3] = (byte) (i >> 8);
                byte[] bArr3 = this.f20538b;
                int i4 = this.f20541e;
                this.f20541e = i4 + 1;
                bArr3[i4] = (byte) (i >> 16);
                byte[] bArr4 = this.f20538b;
                int i5 = this.f20541e;
                this.f20541e = i5 + 1;
                bArr4[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20541e), Integer.valueOf(this.f20540d), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16621a(long j) throws IOException {
            if (!zzen.f20536c || mo16631a() < 10) {
                while ((j & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f20538b;
                        int i = this.f20541e;
                        this.f20541e = i + 1;
                        bArr[i] = (byte) ((((int) j) & C6359n.f32699c) | 128);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20541e), Integer.valueOf(this.f20540d), 1), e);
                    }
                }
                byte[] bArr2 = this.f20538b;
                int i2 = this.f20541e;
                this.f20541e = i2 + 1;
                bArr2[i2] = (byte) j;
                return;
            }
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.f20538b;
                int i3 = this.f20541e;
                this.f20541e = i3 + 1;
                C3269gz.m17642a(bArr3, i3, (byte) ((((int) j) & C6359n.f32699c) | 128));
                j >>>= 7;
            }
            byte[] bArr4 = this.f20538b;
            int i4 = this.f20541e;
            this.f20541e = i4 + 1;
            C3269gz.m17642a(bArr4, i4, (byte) j);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: c */
        public final void mo16610c(long j) throws IOException {
            try {
                byte[] bArr = this.f20538b;
                int i = this.f20541e;
                this.f20541e = i + 1;
                bArr[i] = (byte) j;
                byte[] bArr2 = this.f20538b;
                int i2 = this.f20541e;
                this.f20541e = i2 + 1;
                bArr2[i2] = (byte) (j >> 8);
                byte[] bArr3 = this.f20538b;
                int i3 = this.f20541e;
                this.f20541e = i3 + 1;
                bArr3[i3] = (byte) (j >> 16);
                byte[] bArr4 = this.f20538b;
                int i4 = this.f20541e;
                this.f20541e = i4 + 1;
                bArr4[i4] = (byte) (j >> 24);
                byte[] bArr5 = this.f20538b;
                int i5 = this.f20541e;
                this.f20541e = i5 + 1;
                bArr5[i5] = (byte) (j >> 32);
                byte[] bArr6 = this.f20538b;
                int i6 = this.f20541e;
                this.f20541e = i6 + 1;
                bArr6[i6] = (byte) (j >> 40);
                byte[] bArr7 = this.f20538b;
                int i7 = this.f20541e;
                this.f20541e = i7 + 1;
                bArr7[i7] = (byte) (j >> 48);
                byte[] bArr8 = this.f20538b;
                int i8 = this.f20541e;
                this.f20541e = i8 + 1;
                bArr8[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20541e), Integer.valueOf(this.f20540d), 1), e);
            }
        }

        /* renamed from: c */
        private final void m16609c(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f20538b, this.f20541e, i2);
                this.f20541e += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20541e), Integer.valueOf(this.f20540d), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3150cv
        /* renamed from: a */
        public final void mo16617a(byte[] bArr, int i, int i2) throws IOException {
            m16609c(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo16618a(String str) throws IOException {
            int i = this.f20541e;
            try {
                int g = m16648g(str.length() * 3);
                int g2 = m16648g(str.length());
                if (g2 == g) {
                    this.f20541e = i + g2;
                    int a = C3277hc.m17597a(str, this.f20538b, this.f20541e, mo16631a());
                    this.f20541e = i;
                    mo16616b((a - i) - g2);
                    this.f20541e = a;
                    return;
                }
                mo16616b(C3277hc.m17598a(str));
                this.f20541e = C3277hc.m17597a(str, this.f20538b, this.f20541e, mo16631a());
            } catch (C3280hf e) {
                this.f20541e = i;
                m16684a(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zza(e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final int mo16631a() {
            return this.f20540d - this.f20541e;
        }
    }

    /* renamed from: b */
    public final void m16670b(long j) throws IOException {
        mo16621a(m16638i(j));
    }

    /* renamed from: a */
    public final void m16690a(float f) throws IOException {
        mo16608d(Float.floatToRawIntBits(f));
    }

    /* renamed from: a */
    public final void m16691a(double d) throws IOException {
        mo16610c(Double.doubleToRawLongBits(d));
    }

    /* renamed from: a */
    public final void m16683a(boolean z) throws IOException {
        mo16630a(z ? (byte) 1 : (byte) 0);
    }

    /* renamed from: f */
    public static int m16651f(int i, int i2) {
        return m16655e(i) + m16652f(i2);
    }

    /* renamed from: g */
    public static int m16647g(int i, int i2) {
        return m16655e(i) + m16648g(i2);
    }

    /* renamed from: h */
    public static int m16643h(int i, int i2) {
        return m16655e(i) + m16648g(m16632m(i2));
    }

    /* renamed from: i */
    public static int m16639i(int i, int i2) {
        return m16655e(i) + 4;
    }

    /* renamed from: j */
    public static int m16636j(int i, int i2) {
        return m16655e(i) + 4;
    }

    /* renamed from: d */
    public static int m16658d(int i, long j) {
        return m16655e(i) + m16653e(j);
    }

    /* renamed from: e */
    public static int m16654e(int i, long j) {
        return m16655e(i) + m16653e(j);
    }

    /* renamed from: f */
    public static int m16650f(int i, long j) {
        return m16655e(i) + m16653e(m16638i(j));
    }

    /* renamed from: g */
    public static int m16646g(int i, long j) {
        return m16655e(i) + 8;
    }

    /* renamed from: h */
    public static int m16642h(int i, long j) {
        return m16655e(i) + 8;
    }

    /* renamed from: b */
    public static int m16677b(int i, float f) {
        return m16655e(i) + 4;
    }

    /* renamed from: b */
    public static int m16678b(int i, double d) {
        return m16655e(i) + 8;
    }

    /* renamed from: b */
    public static int m16671b(int i, boolean z) {
        return m16655e(i) + 1;
    }

    /* renamed from: k */
    public static int m16634k(int i, int i2) {
        return m16655e(i) + m16652f(i2);
    }

    /* renamed from: b */
    public static int m16672b(int i, String str) {
        return m16655e(i) + m16667b(str);
    }

    /* renamed from: c */
    public static int m16661c(int i, zzdu zzduVar) {
        int e = m16655e(i);
        int zza2 = zzduVar.zza();
        return e + m16648g(zza2) + zza2;
    }

    /* renamed from: a */
    public static int m16687a(int i, C3206eq eqVar) {
        int e = m16655e(i);
        int b = eqVar.m17940b();
        return e + m16648g(b) + b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m16673b(int i, AbstractC3228fl flVar, AbstractC3245gb gbVar) {
        return m16655e(i) + m16685a(flVar, gbVar);
    }

    /* renamed from: b */
    public static int m16674b(int i, AbstractC3228fl flVar) {
        return (m16655e(1) << 1) + m16647g(2, i) + m16655e(3) + m16669b(flVar);
    }

    /* renamed from: d */
    public static int m16657d(int i, zzdu zzduVar) {
        return (m16655e(1) << 1) + m16647g(2, i) + m16661c(3, zzduVar);
    }

    /* renamed from: b */
    public static int m16675b(int i, C3206eq eqVar) {
        return (m16655e(1) << 1) + m16647g(2, i) + m16687a(3, eqVar);
    }

    /* renamed from: e */
    public static int m16655e(int i) {
        return m16648g(i << 3);
    }

    /* renamed from: f */
    public static int m16652f(int i) {
        if (i >= 0) {
            return m16648g(i);
        }
        return 10;
    }

    /* renamed from: h */
    public static int m16644h(int i) {
        return m16648g(m16632m(i));
    }

    /* renamed from: d */
    public static int m16656d(long j) {
        return m16653e(j);
    }

    /* renamed from: f */
    public static int m16649f(long j) {
        return m16653e(m16638i(j));
    }

    /* renamed from: k */
    public static int m16635k(int i) {
        return m16652f(i);
    }

    /* renamed from: b */
    public static int m16667b(String str) {
        int i;
        try {
            i = C3277hc.m17598a(str);
        } catch (C3280hf unused) {
            i = str.getBytes(C3195ef.f20126a).length;
        }
        return m16648g(i) + i;
    }

    /* renamed from: a */
    public static int m16686a(C3206eq eqVar) {
        int b = eqVar.m17940b();
        return m16648g(b) + b;
    }

    /* renamed from: b */
    public static int m16668b(zzdu zzduVar) {
        int zza2 = zzduVar.zza();
        return m16648g(zza2) + zza2;
    }

    /* renamed from: b */
    public static int m16665b(byte[] bArr) {
        int length = bArr.length;
        return m16648g(length) + length;
    }

    /* renamed from: b */
    public static int m16669b(AbstractC3228fl flVar) {
        int am = flVar.mo17896am();
        return m16648g(am) + am;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m16685a(AbstractC3228fl flVar, AbstractC3245gb gbVar) {
        AbstractC3141cm cmVar = (AbstractC3141cm) flVar;
        int ai = cmVar.mo17990ai();
        if (ai == -1) {
            ai = gbVar.mo17821b(cmVar);
            cmVar.mo17984c(ai);
        }
        return m16648g(ai) + ai;
    }

    /* renamed from: b */
    public final void m16681b() {
        if (mo16631a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: a */
    final void m16684a(String str, C3280hf hfVar) throws IOException {
        f20535b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) hfVar);
        byte[] bytes = str.getBytes(C3195ef.f20126a);
        try {
            mo16616b(bytes.length);
            mo16617a(bytes, 0, bytes.length);
        } catch (zza e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new zza(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: c */
    public static int m16662c(int i, AbstractC3228fl flVar, AbstractC3245gb gbVar) {
        int e = m16655e(i) << 1;
        AbstractC3141cm cmVar = (AbstractC3141cm) flVar;
        int ai = cmVar.mo17990ai();
        if (ai == -1) {
            ai = gbVar.mo17821b(cmVar);
            cmVar.mo17984c(ai);
        }
        return e + ai;
    }

    @Deprecated
    /* renamed from: c */
    public static int m16660c(AbstractC3228fl flVar) {
        return flVar.mo17896am();
    }

    @Deprecated
    /* renamed from: l */
    public static int m16633l(int i) {
        return m16648g(i);
    }
}
