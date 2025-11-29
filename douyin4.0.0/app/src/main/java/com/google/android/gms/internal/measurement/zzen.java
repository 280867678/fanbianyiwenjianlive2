package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlinx.coroutines.scheduling.C7427n;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public abstract class zzen extends AbstractC3513cv {

    /* renamed from: b */
    private static final Logger f22561b = Logger.getLogger(zzen.class.getName());

    /* renamed from: c */
    private static final boolean f22562c = C3632gz.m20239a();

    /* renamed from: a */
    C3534dp f22563a;

    /* renamed from: a */
    public static zzen m19267a(byte[] bArr) {
        return new C3832a(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public static int m19265b(double d) {
        return 8;
    }

    /* renamed from: b */
    public static int m19264b(float f) {
        return 4;
    }

    /* renamed from: b */
    public static int m19251b(boolean z) {
        return 1;
    }

    /* renamed from: e */
    public static int m19238e(long j) {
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
    public static int m19233g(int i) {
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
    public static int m19230g(long j) {
        return 8;
    }

    /* renamed from: h */
    public static int m19226h(long j) {
        return 8;
    }

    /* renamed from: i */
    public static int m19225i(int i) {
        return 4;
    }

    /* renamed from: i */
    private static long m19223i(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: j */
    public static int m19222j(int i) {
        return 4;
    }

    /* renamed from: m */
    private static int m19217m(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: a */
    public abstract int mo19216a();

    /* renamed from: a */
    public abstract void mo19215a(byte b) throws IOException;

    /* renamed from: a */
    public abstract void mo19214a(int i) throws IOException;

    /* renamed from: a */
    public abstract void mo19213a(int i, int i2) throws IOException;

    /* renamed from: a */
    public abstract void mo19212a(int i, long j) throws IOException;

    /* renamed from: a */
    public abstract void mo19211a(int i, AbstractC3591fl flVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo19210a(int i, AbstractC3591fl flVar, AbstractC3608gb gbVar) throws IOException;

    /* renamed from: a */
    public abstract void mo19209a(int i, zzdu zzduVar) throws IOException;

    /* renamed from: a */
    public abstract void mo19208a(int i, String str) throws IOException;

    /* renamed from: a */
    public abstract void mo19207a(int i, boolean z) throws IOException;

    /* renamed from: a */
    public abstract void mo19206a(long j) throws IOException;

    /* renamed from: a */
    public abstract void mo19205a(AbstractC3591fl flVar) throws IOException;

    /* renamed from: a */
    public abstract void mo19204a(zzdu zzduVar) throws IOException;

    /* renamed from: a */
    public abstract void mo19203a(String str) throws IOException;

    /* renamed from: b */
    public abstract void mo19201b(int i) throws IOException;

    /* renamed from: b */
    public abstract void mo19200b(int i, int i2) throws IOException;

    /* renamed from: b */
    public abstract void mo19199b(int i, zzdu zzduVar) throws IOException;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo19198b(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: c */
    public abstract void mo19197c(int i, int i2) throws IOException;

    /* renamed from: c */
    public abstract void mo19196c(int i, long j) throws IOException;

    /* renamed from: c */
    public abstract void mo19195c(long j) throws IOException;

    /* renamed from: d */
    public abstract void mo19193d(int i) throws IOException;

    /* renamed from: e */
    public abstract void mo19192e(int i, int i2) throws IOException;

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
    public final void m19244d(int i, int i2) throws IOException {
        mo19197c(i, m19217m(i2));
    }

    /* renamed from: b */
    public final void m19261b(int i, long j) throws IOException {
        mo19212a(i, m19223i(j));
    }

    /* renamed from: a */
    public final void m19273a(int i, float f) throws IOException {
        mo19192e(i, Float.floatToRawIntBits(f));
    }

    /* renamed from: a */
    public final void m19274a(int i, double d) throws IOException {
        mo19196c(i, Double.doubleToRawLongBits(d));
    }

    /* renamed from: c */
    public final void m19248c(int i) throws IOException {
        mo19201b(m19217m(i));
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
    /* renamed from: com.google.android.gms.internal.measurement.zzen$a */
    /* loaded from: classes.dex */
    static class C3832a extends zzen {

        /* renamed from: b */
        private final byte[] f22564b;

        /* renamed from: c */
        private final int f22565c;

        /* renamed from: d */
        private final int f22566d;

        /* renamed from: e */
        private int f22567e;

        C3832a(byte[] bArr, int i, int i2) {
            super();
            if (bArr != null) {
                int i3 = i2 + 0;
                if ((i2 | 0 | (bArr.length - i3)) >= 0) {
                    this.f22564b = bArr;
                    this.f22565c = 0;
                    this.f22567e = 0;
                    this.f22566d = i3;
                    return;
                }
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            throw new NullPointerException("buffer");
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19213a(int i, int i2) throws IOException {
            mo19201b((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: b */
        public final void mo19200b(int i, int i2) throws IOException {
            mo19213a(i, 0);
            mo19214a(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: c */
        public final void mo19197c(int i, int i2) throws IOException {
            mo19213a(i, 0);
            mo19201b(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: e */
        public final void mo19192e(int i, int i2) throws IOException {
            mo19213a(i, 5);
            mo19193d(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19212a(int i, long j) throws IOException {
            mo19213a(i, 0);
            mo19206a(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: c */
        public final void mo19196c(int i, long j) throws IOException {
            mo19213a(i, 1);
            mo19195c(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19207a(int i, boolean z) throws IOException {
            mo19213a(i, 0);
            mo19215a(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19208a(int i, String str) throws IOException {
            mo19213a(i, 2);
            mo19203a(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19209a(int i, zzdu zzduVar) throws IOException {
            mo19213a(i, 2);
            mo19204a(zzduVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19204a(zzdu zzduVar) throws IOException {
            mo19201b(zzduVar.zza());
            zzduVar.mo19282a(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: b */
        public final void mo19198b(byte[] bArr, int i, int i2) throws IOException {
            mo19201b(i2);
            m19194c(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        final void mo19210a(int i, AbstractC3591fl flVar, AbstractC3608gb gbVar) throws IOException {
            mo19213a(i, 2);
            AbstractC3504cm cmVar = (AbstractC3504cm) flVar;
            int ai = cmVar.mo20575ai();
            if (ai == -1) {
                ai = gbVar.mo20406b(cmVar);
                cmVar.mo20569c(ai);
            }
            mo19201b(ai);
            gbVar.mo20409a((AbstractC3608gb) flVar, (AbstractC3652ho) this.f22563a);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19211a(int i, AbstractC3591fl flVar) throws IOException {
            mo19213a(1, 3);
            mo19197c(2, i);
            mo19213a(3, 2);
            mo19205a(flVar);
            mo19213a(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: b */
        public final void mo19199b(int i, zzdu zzduVar) throws IOException {
            mo19213a(1, 3);
            mo19197c(2, i);
            mo19209a(3, zzduVar);
            mo19213a(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19205a(AbstractC3591fl flVar) throws IOException {
            mo19201b(flVar.mo20481am());
            flVar.mo20483a(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19215a(byte b) throws IOException {
            try {
                byte[] bArr = this.f22564b;
                int i = this.f22567e;
                this.f22567e = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f22567e), Integer.valueOf(this.f22566d), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19214a(int i) throws IOException {
            if (i >= 0) {
                mo19201b(i);
            } else {
                mo19206a(i);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: b */
        public final void mo19201b(int i) throws IOException {
            if (!zzen.f22562c || C3510cs.m20684a() || mo19216a() < 5) {
                while ((i & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f22564b;
                        int i2 = this.f22567e;
                        this.f22567e = i2 + 1;
                        bArr[i2] = (byte) ((i & C7427n.f36217c) | 128);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f22567e), Integer.valueOf(this.f22566d), 1), e);
                    }
                }
                byte[] bArr2 = this.f22564b;
                int i3 = this.f22567e;
                this.f22567e = i3 + 1;
                bArr2[i3] = (byte) i;
            } else if ((i & (-128)) == 0) {
                byte[] bArr3 = this.f22564b;
                int i4 = this.f22567e;
                this.f22567e = i4 + 1;
                C3632gz.m20227a(bArr3, i4, (byte) i);
            } else {
                byte[] bArr4 = this.f22564b;
                int i5 = this.f22567e;
                this.f22567e = i5 + 1;
                C3632gz.m20227a(bArr4, i5, (byte) (i | 128));
                int i6 = i >>> 7;
                if ((i6 & (-128)) == 0) {
                    byte[] bArr5 = this.f22564b;
                    int i7 = this.f22567e;
                    this.f22567e = i7 + 1;
                    C3632gz.m20227a(bArr5, i7, (byte) i6);
                    return;
                }
                byte[] bArr6 = this.f22564b;
                int i8 = this.f22567e;
                this.f22567e = i8 + 1;
                C3632gz.m20227a(bArr6, i8, (byte) (i6 | 128));
                int i9 = i6 >>> 7;
                if ((i9 & (-128)) == 0) {
                    byte[] bArr7 = this.f22564b;
                    int i10 = this.f22567e;
                    this.f22567e = i10 + 1;
                    C3632gz.m20227a(bArr7, i10, (byte) i9);
                    return;
                }
                byte[] bArr8 = this.f22564b;
                int i11 = this.f22567e;
                this.f22567e = i11 + 1;
                C3632gz.m20227a(bArr8, i11, (byte) (i9 | 128));
                int i12 = i9 >>> 7;
                if ((i12 & (-128)) == 0) {
                    byte[] bArr9 = this.f22564b;
                    int i13 = this.f22567e;
                    this.f22567e = i13 + 1;
                    C3632gz.m20227a(bArr9, i13, (byte) i12);
                    return;
                }
                byte[] bArr10 = this.f22564b;
                int i14 = this.f22567e;
                this.f22567e = i14 + 1;
                C3632gz.m20227a(bArr10, i14, (byte) (i12 | 128));
                byte[] bArr11 = this.f22564b;
                int i15 = this.f22567e;
                this.f22567e = i15 + 1;
                C3632gz.m20227a(bArr11, i15, (byte) (i12 >>> 7));
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: d */
        public final void mo19193d(int i) throws IOException {
            try {
                byte[] bArr = this.f22564b;
                int i2 = this.f22567e;
                this.f22567e = i2 + 1;
                bArr[i2] = (byte) i;
                byte[] bArr2 = this.f22564b;
                int i3 = this.f22567e;
                this.f22567e = i3 + 1;
                bArr2[i3] = (byte) (i >> 8);
                byte[] bArr3 = this.f22564b;
                int i4 = this.f22567e;
                this.f22567e = i4 + 1;
                bArr3[i4] = (byte) (i >> 16);
                byte[] bArr4 = this.f22564b;
                int i5 = this.f22567e;
                this.f22567e = i5 + 1;
                bArr4[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f22567e), Integer.valueOf(this.f22566d), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19206a(long j) throws IOException {
            if (!zzen.f22562c || mo19216a() < 10) {
                while ((j & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f22564b;
                        int i = this.f22567e;
                        this.f22567e = i + 1;
                        bArr[i] = (byte) ((((int) j) & C7427n.f36217c) | 128);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f22567e), Integer.valueOf(this.f22566d), 1), e);
                    }
                }
                byte[] bArr2 = this.f22564b;
                int i2 = this.f22567e;
                this.f22567e = i2 + 1;
                bArr2[i2] = (byte) j;
                return;
            }
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.f22564b;
                int i3 = this.f22567e;
                this.f22567e = i3 + 1;
                C3632gz.m20227a(bArr3, i3, (byte) ((((int) j) & C7427n.f36217c) | 128));
                j >>>= 7;
            }
            byte[] bArr4 = this.f22564b;
            int i4 = this.f22567e;
            this.f22567e = i4 + 1;
            C3632gz.m20227a(bArr4, i4, (byte) j);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: c */
        public final void mo19195c(long j) throws IOException {
            try {
                byte[] bArr = this.f22564b;
                int i = this.f22567e;
                this.f22567e = i + 1;
                bArr[i] = (byte) j;
                byte[] bArr2 = this.f22564b;
                int i2 = this.f22567e;
                this.f22567e = i2 + 1;
                bArr2[i2] = (byte) (j >> 8);
                byte[] bArr3 = this.f22564b;
                int i3 = this.f22567e;
                this.f22567e = i3 + 1;
                bArr3[i3] = (byte) (j >> 16);
                byte[] bArr4 = this.f22564b;
                int i4 = this.f22567e;
                this.f22567e = i4 + 1;
                bArr4[i4] = (byte) (j >> 24);
                byte[] bArr5 = this.f22564b;
                int i5 = this.f22567e;
                this.f22567e = i5 + 1;
                bArr5[i5] = (byte) (j >> 32);
                byte[] bArr6 = this.f22564b;
                int i6 = this.f22567e;
                this.f22567e = i6 + 1;
                bArr6[i6] = (byte) (j >> 40);
                byte[] bArr7 = this.f22564b;
                int i7 = this.f22567e;
                this.f22567e = i7 + 1;
                bArr7[i7] = (byte) (j >> 48);
                byte[] bArr8 = this.f22564b;
                int i8 = this.f22567e;
                this.f22567e = i8 + 1;
                bArr8[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f22567e), Integer.valueOf(this.f22566d), 1), e);
            }
        }

        /* renamed from: c */
        private final void m19194c(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f22564b, this.f22567e, i2);
                this.f22567e += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f22567e), Integer.valueOf(this.f22566d), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.AbstractC3513cv
        /* renamed from: a */
        public final void mo19202a(byte[] bArr, int i, int i2) throws IOException {
            m19194c(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final void mo19203a(String str) throws IOException {
            int i = this.f22567e;
            try {
                int g = m19233g(str.length() * 3);
                int g2 = m19233g(str.length());
                if (g2 == g) {
                    this.f22567e = i + g2;
                    int a = C3640hc.m20182a(str, this.f22564b, this.f22567e, mo19216a());
                    this.f22567e = i;
                    mo19201b((a - i) - g2);
                    this.f22567e = a;
                    return;
                }
                mo19201b(C3640hc.m20183a(str));
                this.f22567e = C3640hc.m20182a(str, this.f22564b, this.f22567e, mo19216a());
            } catch (C3643hf e) {
                this.f22567e = i;
                m19269a(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zza(e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzen
        /* renamed from: a */
        public final int mo19216a() {
            return this.f22566d - this.f22567e;
        }
    }

    /* renamed from: b */
    public final void m19255b(long j) throws IOException {
        mo19206a(m19223i(j));
    }

    /* renamed from: a */
    public final void m19275a(float f) throws IOException {
        mo19193d(Float.floatToRawIntBits(f));
    }

    /* renamed from: a */
    public final void m19276a(double d) throws IOException {
        mo19195c(Double.doubleToRawLongBits(d));
    }

    /* renamed from: a */
    public final void m19268a(boolean z) throws IOException {
        mo19215a(z ? (byte) 1 : (byte) 0);
    }

    /* renamed from: f */
    public static int m19236f(int i, int i2) {
        return m19240e(i) + m19237f(i2);
    }

    /* renamed from: g */
    public static int m19232g(int i, int i2) {
        return m19240e(i) + m19233g(i2);
    }

    /* renamed from: h */
    public static int m19228h(int i, int i2) {
        return m19240e(i) + m19233g(m19217m(i2));
    }

    /* renamed from: i */
    public static int m19224i(int i, int i2) {
        return m19240e(i) + 4;
    }

    /* renamed from: j */
    public static int m19221j(int i, int i2) {
        return m19240e(i) + 4;
    }

    /* renamed from: d */
    public static int m19243d(int i, long j) {
        return m19240e(i) + m19238e(j);
    }

    /* renamed from: e */
    public static int m19239e(int i, long j) {
        return m19240e(i) + m19238e(j);
    }

    /* renamed from: f */
    public static int m19235f(int i, long j) {
        return m19240e(i) + m19238e(m19223i(j));
    }

    /* renamed from: g */
    public static int m19231g(int i, long j) {
        return m19240e(i) + 8;
    }

    /* renamed from: h */
    public static int m19227h(int i, long j) {
        return m19240e(i) + 8;
    }

    /* renamed from: b */
    public static int m19262b(int i, float f) {
        return m19240e(i) + 4;
    }

    /* renamed from: b */
    public static int m19263b(int i, double d) {
        return m19240e(i) + 8;
    }

    /* renamed from: b */
    public static int m19256b(int i, boolean z) {
        return m19240e(i) + 1;
    }

    /* renamed from: k */
    public static int m19219k(int i, int i2) {
        return m19240e(i) + m19237f(i2);
    }

    /* renamed from: b */
    public static int m19257b(int i, String str) {
        return m19240e(i) + m19252b(str);
    }

    /* renamed from: c */
    public static int m19246c(int i, zzdu zzduVar) {
        int e = m19240e(i);
        int zza2 = zzduVar.zza();
        return e + m19233g(zza2) + zza2;
    }

    /* renamed from: a */
    public static int m19272a(int i, C3569eq eqVar) {
        int e = m19240e(i);
        int b = eqVar.m20525b();
        return e + m19233g(b) + b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m19258b(int i, AbstractC3591fl flVar, AbstractC3608gb gbVar) {
        return m19240e(i) + m19270a(flVar, gbVar);
    }

    /* renamed from: b */
    public static int m19259b(int i, AbstractC3591fl flVar) {
        return (m19240e(1) << 1) + m19232g(2, i) + m19240e(3) + m19254b(flVar);
    }

    /* renamed from: d */
    public static int m19242d(int i, zzdu zzduVar) {
        return (m19240e(1) << 1) + m19232g(2, i) + m19246c(3, zzduVar);
    }

    /* renamed from: b */
    public static int m19260b(int i, C3569eq eqVar) {
        return (m19240e(1) << 1) + m19232g(2, i) + m19272a(3, eqVar);
    }

    /* renamed from: e */
    public static int m19240e(int i) {
        return m19233g(i << 3);
    }

    /* renamed from: f */
    public static int m19237f(int i) {
        if (i >= 0) {
            return m19233g(i);
        }
        return 10;
    }

    /* renamed from: h */
    public static int m19229h(int i) {
        return m19233g(m19217m(i));
    }

    /* renamed from: d */
    public static int m19241d(long j) {
        return m19238e(j);
    }

    /* renamed from: f */
    public static int m19234f(long j) {
        return m19238e(m19223i(j));
    }

    /* renamed from: k */
    public static int m19220k(int i) {
        return m19237f(i);
    }

    /* renamed from: b */
    public static int m19252b(String str) {
        int i;
        try {
            i = C3640hc.m20183a(str);
        } catch (C3643hf unused) {
            i = str.getBytes(C3558ef.f22152a).length;
        }
        return m19233g(i) + i;
    }

    /* renamed from: a */
    public static int m19271a(C3569eq eqVar) {
        int b = eqVar.m20525b();
        return m19233g(b) + b;
    }

    /* renamed from: b */
    public static int m19253b(zzdu zzduVar) {
        int zza2 = zzduVar.zza();
        return m19233g(zza2) + zza2;
    }

    /* renamed from: b */
    public static int m19250b(byte[] bArr) {
        int length = bArr.length;
        return m19233g(length) + length;
    }

    /* renamed from: b */
    public static int m19254b(AbstractC3591fl flVar) {
        int am = flVar.mo20481am();
        return m19233g(am) + am;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m19270a(AbstractC3591fl flVar, AbstractC3608gb gbVar) {
        AbstractC3504cm cmVar = (AbstractC3504cm) flVar;
        int ai = cmVar.mo20575ai();
        if (ai == -1) {
            ai = gbVar.mo20406b(cmVar);
            cmVar.mo20569c(ai);
        }
        return m19233g(ai) + ai;
    }

    /* renamed from: b */
    public final void m19266b() {
        if (mo19216a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* renamed from: a */
    final void m19269a(String str, C3643hf hfVar) throws IOException {
        f22561b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) hfVar);
        byte[] bytes = str.getBytes(C3558ef.f22152a);
        try {
            mo19201b(bytes.length);
            mo19202a(bytes, 0, bytes.length);
        } catch (zza e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new zza(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: c */
    public static int m19247c(int i, AbstractC3591fl flVar, AbstractC3608gb gbVar) {
        int e = m19240e(i) << 1;
        AbstractC3504cm cmVar = (AbstractC3504cm) flVar;
        int ai = cmVar.mo20575ai();
        if (ai == -1) {
            ai = gbVar.mo20406b(cmVar);
            cmVar.mo20569c(ai);
        }
        return e + ai;
    }

    @Deprecated
    /* renamed from: c */
    public static int m19245c(AbstractC3591fl flVar) {
        return flVar.mo20481am();
    }

    @Deprecated
    /* renamed from: l */
    public static int m19218l(int i) {
        return m19233g(i);
    }
}
