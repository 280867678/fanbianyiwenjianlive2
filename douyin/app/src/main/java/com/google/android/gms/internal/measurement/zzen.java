package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.coroutines.scheduling.m;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public abstract class zzen extends v2 {

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f6393b = Logger.getLogger(zzen.class.getName());

    /* renamed from: c  reason: collision with root package name */
    private static final boolean f6394c = z6.a();

    /* renamed from: a  reason: collision with root package name */
    p3 f6395a;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* loaded from: classes.dex */
    static class a extends zzen {

        /* renamed from: d  reason: collision with root package name */
        private final byte[] f6396d;
        private final int e;
        private final int f;
        private int g;

        a(byte[] bArr, int i, int i2) {
            super();
            if (bArr != null) {
                int i3 = i2 + 0;
                if ((i2 | 0 | (bArr.length - i3)) >= 0) {
                    this.f6396d = bArr;
                    this.e = 0;
                    this.g = 0;
                    this.f = i3;
                    return;
                }
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            throw new NullPointerException("buffer");
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(int i, int i2) throws IOException {
            b((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void b(int i, int i2) throws IOException {
            a(i, 0);
            a(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void c(int i, int i2) throws IOException {
            a(i, 0);
            b(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void d(int i) throws IOException {
            try {
                byte[] bArr = this.f6396d;
                int i2 = this.g;
                this.g = i2 + 1;
                bArr[i2] = (byte) i;
                byte[] bArr2 = this.f6396d;
                int i3 = this.g;
                this.g = i3 + 1;
                bArr2[i3] = (byte) (i >> 8);
                byte[] bArr3 = this.f6396d;
                int i4 = this.g;
                this.g = i4 + 1;
                bArr3[i4] = (byte) (i >> 16);
                byte[] bArr4 = this.f6396d;
                int i5 = this.g;
                this.g = i5 + 1;
                bArr4[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void e(int i, int i2) throws IOException {
            a(i, 5);
            d(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(int i, long j) throws IOException {
            a(i, 0);
            a(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void b(byte[] bArr, int i, int i2) throws IOException {
            b(i2);
            c(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void c(int i, long j) throws IOException {
            a(i, 1);
            c(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(int i, boolean z) throws IOException {
            a(i, 0);
            a(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void b(int i, zzdu zzduVar) throws IOException {
            a(1, 3);
            c(2, i);
            a(3, zzduVar);
            a(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void c(long j) throws IOException {
            try {
                byte[] bArr = this.f6396d;
                int i = this.g;
                this.g = i + 1;
                bArr[i] = (byte) j;
                byte[] bArr2 = this.f6396d;
                int i2 = this.g;
                this.g = i2 + 1;
                bArr2[i2] = (byte) (j >> 8);
                byte[] bArr3 = this.f6396d;
                int i3 = this.g;
                this.g = i3 + 1;
                bArr3[i3] = (byte) (j >> 16);
                byte[] bArr4 = this.f6396d;
                int i4 = this.g;
                this.g = i4 + 1;
                bArr4[i4] = (byte) (j >> 24);
                byte[] bArr5 = this.f6396d;
                int i5 = this.g;
                this.g = i5 + 1;
                bArr5[i5] = (byte) (j >> 32);
                byte[] bArr6 = this.f6396d;
                int i6 = this.g;
                this.g = i6 + 1;
                bArr6[i6] = (byte) (j >> 40);
                byte[] bArr7 = this.f6396d;
                int i7 = this.g;
                this.g = i7 + 1;
                bArr7[i7] = (byte) (j >> 48);
                byte[] bArr8 = this.f6396d;
                int i8 = this.g;
                this.g = i8 + 1;
                bArr8[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(int i, String str) throws IOException {
            a(i, 2);
            a(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(int i, zzdu zzduVar) throws IOException {
            a(i, 2);
            a(zzduVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void b(int i) throws IOException {
            if (!zzen.f6394c || s2.a() || a() < 5) {
                while ((i & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f6396d;
                        int i2 = this.g;
                        this.g = i2 + 1;
                        bArr[i2] = (byte) ((i & m.f10251c) | 128);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
                    }
                }
                byte[] bArr2 = this.f6396d;
                int i3 = this.g;
                this.g = i3 + 1;
                bArr2[i3] = (byte) i;
            } else if ((i & (-128)) == 0) {
                byte[] bArr3 = this.f6396d;
                int i4 = this.g;
                this.g = i4 + 1;
                z6.a(bArr3, i4, (byte) i);
            } else {
                byte[] bArr4 = this.f6396d;
                int i5 = this.g;
                this.g = i5 + 1;
                z6.a(bArr4, i5, (byte) (i | 128));
                int i6 = i >>> 7;
                if ((i6 & (-128)) == 0) {
                    byte[] bArr5 = this.f6396d;
                    int i7 = this.g;
                    this.g = i7 + 1;
                    z6.a(bArr5, i7, (byte) i6);
                    return;
                }
                byte[] bArr6 = this.f6396d;
                int i8 = this.g;
                this.g = i8 + 1;
                z6.a(bArr6, i8, (byte) (i6 | 128));
                int i9 = i6 >>> 7;
                if ((i9 & (-128)) == 0) {
                    byte[] bArr7 = this.f6396d;
                    int i10 = this.g;
                    this.g = i10 + 1;
                    z6.a(bArr7, i10, (byte) i9);
                    return;
                }
                byte[] bArr8 = this.f6396d;
                int i11 = this.g;
                this.g = i11 + 1;
                z6.a(bArr8, i11, (byte) (i9 | 128));
                int i12 = i9 >>> 7;
                if ((i12 & (-128)) == 0) {
                    byte[] bArr9 = this.f6396d;
                    int i13 = this.g;
                    this.g = i13 + 1;
                    z6.a(bArr9, i13, (byte) i12);
                    return;
                }
                byte[] bArr10 = this.f6396d;
                int i14 = this.g;
                this.g = i14 + 1;
                z6.a(bArr10, i14, (byte) (i12 | 128));
                byte[] bArr11 = this.f6396d;
                int i15 = this.g;
                this.g = i15 + 1;
                z6.a(bArr11, i15, (byte) (i12 >>> 7));
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(zzdu zzduVar) throws IOException {
            b(zzduVar.zza());
            zzduVar.a(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        final void a(int i, l5 l5Var, b6 b6Var) throws IOException {
            a(i, 2);
            m2 m2Var = (m2) l5Var;
            int h = m2Var.h();
            if (h == -1) {
                h = b6Var.d(m2Var);
                m2Var.a(h);
            }
            b(h);
            b6Var.a((b6) l5Var, (o7) this.f6395a);
        }

        private final void c(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f6396d, this.g, i2);
                this.g += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(int i, l5 l5Var) throws IOException {
            a(1, 3);
            c(2, i);
            a(3, 2);
            a(l5Var);
            a(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(l5 l5Var) throws IOException {
            b(l5Var.f());
            l5Var.a(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(byte b2) throws IOException {
            try {
                byte[] bArr = this.f6396d;
                int i = this.g;
                this.g = i + 1;
                bArr[i] = b2;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(int i) throws IOException {
            if (i >= 0) {
                b(i);
            } else {
                a(i);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(long j) throws IOException {
            if (!zzen.f6394c || a() < 10) {
                while ((j & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f6396d;
                        int i = this.g;
                        this.g = i + 1;
                        bArr[i] = (byte) ((((int) j) & m.f10251c) | 128);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
                    }
                }
                byte[] bArr2 = this.f6396d;
                int i2 = this.g;
                this.g = i2 + 1;
                bArr2[i2] = (byte) j;
                return;
            }
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.f6396d;
                int i3 = this.g;
                this.g = i3 + 1;
                z6.a(bArr3, i3, (byte) ((((int) j) & m.f10251c) | 128));
                j >>>= 7;
            }
            byte[] bArr4 = this.f6396d;
            int i4 = this.g;
            this.g = i4 + 1;
            z6.a(bArr4, i4, (byte) j);
        }

        @Override // com.google.android.gms.internal.measurement.v2
        public final void a(byte[] bArr, int i, int i2) throws IOException {
            c(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final void a(String str) throws IOException {
            int i = this.g;
            try {
                int g = zzen.g(str.length() * 3);
                int g2 = zzen.g(str.length());
                if (g2 == g) {
                    this.g = i + g2;
                    int a2 = c7.a(str, this.f6396d, this.g, a());
                    this.g = i;
                    b((a2 - i) - g2);
                    this.g = a2;
                    return;
                }
                b(c7.a(str));
                this.g = c7.a(str, this.f6396d, this.g, a());
            } catch (f7 e) {
                this.g = i;
                a(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zza(e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        public final int a() {
            return this.f - this.g;
        }
    }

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
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r0 = r3.length()
                java.lang.String r1 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
                if (r0 == 0) goto L_0x0011
                java.lang.String r3 = r1.concat(r3)
                goto L_0x0016
            L_0x0011:
                java.lang.String r3 = new java.lang.String
                r3.<init>(r1)
            L_0x0016:
                r2.<init>(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzen.zza.<init>(java.lang.String, java.lang.Throwable):void");
        }
    }

    private zzen() {
    }

    public static zzen a(byte[] bArr) {
        return new a(bArr, 0, bArr.length);
    }

    public static int b(double d2) {
        return 8;
    }

    public static int b(float f) {
        return 4;
    }

    public static int b(boolean z) {
        return 1;
    }

    public static int e(int i, long j) {
        return e(i) + e(j);
    }

    public static int e(long j) {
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

    public static int f(int i, int i2) {
        return e(i) + f(i2);
    }

    public static int g(int i) {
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

    public static int g(int i, int i2) {
        return e(i) + g(i2);
    }

    public static int g(long j) {
        return 8;
    }

    public static int h(int i, int i2) {
        return e(i) + g(m(i2));
    }

    public static int h(long j) {
        return 8;
    }

    public static int i(int i) {
        return 4;
    }

    public static int i(int i, int i2) {
        return e(i) + 4;
    }

    private static long i(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int j(int i) {
        return 4;
    }

    public static int j(int i, int i2) {
        return e(i) + 4;
    }

    public static int k(int i, int i2) {
        return e(i) + f(i2);
    }

    @Deprecated
    public static int l(int i) {
        return g(i);
    }

    private static int m(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public abstract int a();

    public abstract void a(byte b2) throws IOException;

    public abstract void a(int i) throws IOException;

    public abstract void a(int i, int i2) throws IOException;

    public abstract void a(int i, long j) throws IOException;

    public abstract void a(int i, l5 l5Var) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(int i, l5 l5Var, b6 b6Var) throws IOException;

    public abstract void a(int i, zzdu zzduVar) throws IOException;

    public abstract void a(int i, String str) throws IOException;

    public abstract void a(int i, boolean z) throws IOException;

    public abstract void a(long j) throws IOException;

    public abstract void a(l5 l5Var) throws IOException;

    public abstract void a(zzdu zzduVar) throws IOException;

    public abstract void a(String str) throws IOException;

    public abstract void b(int i) throws IOException;

    public abstract void b(int i, int i2) throws IOException;

    public final void b(int i, long j) throws IOException {
        a(i, i(j));
    }

    public abstract void b(int i, zzdu zzduVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void b(byte[] bArr, int i, int i2) throws IOException;

    public final void c(int i) throws IOException {
        b(m(i));
    }

    public abstract void c(int i, int i2) throws IOException;

    public abstract void c(int i, long j) throws IOException;

    public abstract void c(long j) throws IOException;

    public abstract void d(int i) throws IOException;

    public final void d(int i, int i2) throws IOException {
        c(i, m(i2));
    }

    public abstract void e(int i, int i2) throws IOException;

    public static int c(int i, zzdu zzduVar) {
        int e = e(i);
        int zza2 = zzduVar.zza();
        return e + g(zza2) + zza2;
    }

    public static int d(int i, long j) {
        return e(i) + e(j);
    }

    public static int e(int i) {
        return g(i << 3);
    }

    public static int f(int i, long j) {
        return e(i) + e(i(j));
    }

    public static int g(int i, long j) {
        return e(i) + 8;
    }

    public final void b(long j) throws IOException {
        a(i(j));
    }

    public static int b(int i, float f) {
        return e(i) + 4;
    }

    public static int h(int i, long j) {
        return e(i) + 8;
    }

    public static int k(int i) {
        return f(i);
    }

    public final void a(int i, float f) throws IOException {
        e(i, Float.floatToRawIntBits(f));
    }

    public static int b(int i, double d2) {
        return e(i) + 8;
    }

    public static int d(int i, zzdu zzduVar) {
        return (e(1) << 1) + g(2, i) + c(3, zzduVar);
    }

    public static int f(int i) {
        if (i >= 0) {
            return g(i);
        }
        return 10;
    }

    public static int h(int i) {
        return g(m(i));
    }

    public final void a(int i, double d2) throws IOException {
        c(i, Double.doubleToRawLongBits(d2));
    }

    public static int b(int i, boolean z) {
        return e(i) + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public static int c(int i, l5 l5Var, b6 b6Var) {
        int e = e(i) << 1;
        m2 m2Var = (m2) l5Var;
        int h = m2Var.h();
        if (h == -1) {
            h = b6Var.d(m2Var);
            m2Var.a(h);
        }
        return e + h;
    }

    public static int f(long j) {
        return e(i(j));
    }

    public final void a(float f) throws IOException {
        d(Float.floatToRawIntBits(f));
    }

    public static int b(int i, String str) {
        return e(i) + b(str);
    }

    public final void a(double d2) throws IOException {
        c(Double.doubleToRawLongBits(d2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(int i, l5 l5Var, b6 b6Var) {
        return e(i) + a(l5Var, b6Var);
    }

    public static int d(long j) {
        return e(j);
    }

    public final void a(boolean z) throws IOException {
        a(z ? (byte) 1 : (byte) 0);
    }

    public static int a(int i, q4 q4Var) {
        int e = e(i);
        int a2 = q4Var.a();
        return e + g(a2) + a2;
    }

    public static int b(int i, l5 l5Var) {
        return (e(1) << 1) + g(2, i) + e(3) + b(l5Var);
    }

    @Deprecated
    public static int c(l5 l5Var) {
        return l5Var.f();
    }

    public static int a(q4 q4Var) {
        int a2 = q4Var.a();
        return g(a2) + a2;
    }

    public static int b(int i, q4 q4Var) {
        return (e(1) << 1) + g(2, i) + a(3, q4Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(l5 l5Var, b6 b6Var) {
        m2 m2Var = (m2) l5Var;
        int h = m2Var.h();
        if (h == -1) {
            h = b6Var.d(m2Var);
            m2Var.a(h);
        }
        return g(h) + h;
    }

    public static int b(String str) {
        int i;
        try {
            i = c7.a(str);
        } catch (f7 unused) {
            i = str.getBytes(f4.f6199a).length;
        }
        return g(i) + i;
    }

    public static int b(zzdu zzduVar) {
        int zza2 = zzduVar.zza();
        return g(zza2) + zza2;
    }

    final void a(String str, f7 f7Var) throws IOException {
        f6393b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) f7Var);
        byte[] bytes = str.getBytes(f4.f6199a);
        try {
            b(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (zza e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new zza(e2);
        }
    }

    public static int b(byte[] bArr) {
        int length = bArr.length;
        return g(length) + length;
    }

    public static int b(l5 l5Var) {
        int f = l5Var.f();
        return g(f) + f;
    }

    public final void b() {
        if (a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }
}
