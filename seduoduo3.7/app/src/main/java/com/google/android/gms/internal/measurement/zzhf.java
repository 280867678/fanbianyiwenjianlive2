package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzhf extends zzgn {

    /* renamed from: a */
    public static final Logger f20548a = Logger.getLogger(zzhf.class.getName());

    /* renamed from: b */
    public static final boolean f20549b = zzkt.m23225a();

    /* renamed from: c */
    public zzhh f20550c;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    public static class zza extends IOException {
        public zza() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zza(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public zza(java.lang.String r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r0 = r3.length()
                java.lang.String r1 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
                if (r0 == 0) goto L11
                java.lang.String r3 = r1.concat(r3)
                goto L16
            L11:
                java.lang.String r3 = new java.lang.String
                r3.<init>(r1)
            L16:
                r2.<init>(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzhf.zza.<init>(java.lang.String, java.lang.Throwable):void");
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    static class zzb extends zzhf {

        /* renamed from: d */
        public final byte[] f20551d;

        /* renamed from: e */
        public final int f20552e;

        /* renamed from: f */
        public final int f20553f;

        /* renamed from: g */
        public int f20554g;

        public zzb(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            } else if ((i2 | 0 | (bArr.length - i2)) >= 0) {
                this.f20551d = bArr;
                this.f20552e = 0;
                this.f20554g = 0;
                this.f20553f = i2;
            } else {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23650a(int i, int i2) throws IOException {
            mo23638b((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: b */
        public final void mo23637b(int i, int i2) throws IOException {
            mo23650a(i, 0);
            mo23651a(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: c */
        public final void mo23634c(int i, int i2) throws IOException {
            mo23650a(i, 0);
            mo23638b(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: d */
        public final void mo23630d(int i) throws IOException {
            try {
                byte[] bArr = this.f20551d;
                int i2 = this.f20554g;
                this.f20554g = i2 + 1;
                bArr[i2] = (byte) i;
                byte[] bArr2 = this.f20551d;
                int i3 = this.f20554g;
                this.f20554g = i3 + 1;
                bArr2[i3] = (byte) (i >> 8);
                byte[] bArr3 = this.f20551d;
                int i4 = this.f20554g;
                this.f20554g = i4 + 1;
                bArr3[i4] = (byte) (i >> 16);
                byte[] bArr4 = this.f20551d;
                int i5 = this.f20554g;
                this.f20554g = i5 + 1;
                bArr4[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20554g), Integer.valueOf(this.f20553f), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: e */
        public final void mo23629e(int i, int i2) throws IOException {
            mo23650a(i, 5);
            mo23630d(i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23649a(int i, long j) throws IOException {
            mo23650a(i, 0);
            mo23643a(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: b */
        public final void mo23635b(byte[] bArr, int i, int i2) throws IOException {
            mo23638b(i2);
            m23631c(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: c */
        public final void mo23633c(int i, long j) throws IOException {
            mo23650a(i, 1);
            mo23632c(j);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23644a(int i, boolean z) throws IOException {
            mo23650a(i, 0);
            mo23652a(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: b */
        public final void mo23636b(int i, zzgm zzgmVar) throws IOException {
            mo23650a(1, 3);
            mo23634c(2, i);
            mo23648a(3, zzgmVar);
            mo23650a(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: c */
        public final void mo23632c(long j) throws IOException {
            try {
                byte[] bArr = this.f20551d;
                int i = this.f20554g;
                this.f20554g = i + 1;
                bArr[i] = (byte) j;
                byte[] bArr2 = this.f20551d;
                int i2 = this.f20554g;
                this.f20554g = i2 + 1;
                bArr2[i2] = (byte) (j >> 8);
                byte[] bArr3 = this.f20551d;
                int i3 = this.f20554g;
                this.f20554g = i3 + 1;
                bArr3[i3] = (byte) (j >> 16);
                byte[] bArr4 = this.f20551d;
                int i4 = this.f20554g;
                this.f20554g = i4 + 1;
                bArr4[i4] = (byte) (j >> 24);
                byte[] bArr5 = this.f20551d;
                int i5 = this.f20554g;
                this.f20554g = i5 + 1;
                bArr5[i5] = (byte) (j >> 32);
                byte[] bArr6 = this.f20551d;
                int i6 = this.f20554g;
                this.f20554g = i6 + 1;
                bArr6[i6] = (byte) (j >> 40);
                byte[] bArr7 = this.f20551d;
                int i7 = this.f20554g;
                this.f20554g = i7 + 1;
                bArr7[i7] = (byte) (j >> 48);
                byte[] bArr8 = this.f20551d;
                int i8 = this.f20554g;
                this.f20554g = i8 + 1;
                bArr8[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20554g), Integer.valueOf(this.f20553f), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23645a(int i, String str) throws IOException {
            mo23650a(i, 2);
            mo23640a(str);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23648a(int i, zzgm zzgmVar) throws IOException {
            mo23650a(i, 2);
            mo23642a(zzgmVar);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: b */
        public final void mo23638b(int i) throws IOException {
            if (!zzhf.f20549b || zzgj.m23791a() || mo23653a() < 5) {
                while ((i & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f20551d;
                        int i2 = this.f20554g;
                        this.f20554g = i2 + 1;
                        bArr[i2] = (byte) ((i & 127) | 128);
                        i >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20554g), Integer.valueOf(this.f20553f), 1), e);
                    }
                }
                byte[] bArr2 = this.f20551d;
                int i3 = this.f20554g;
                this.f20554g = i3 + 1;
                bArr2[i3] = (byte) i;
            } else if ((i & (-128)) == 0) {
                byte[] bArr3 = this.f20551d;
                int i4 = this.f20554g;
                this.f20554g = i4 + 1;
                zzkt.m23213a(bArr3, i4, (byte) i);
            } else {
                byte[] bArr4 = this.f20551d;
                int i5 = this.f20554g;
                this.f20554g = i5 + 1;
                zzkt.m23213a(bArr4, i5, (byte) (i | 128));
                int i6 = i >>> 7;
                if ((i6 & (-128)) == 0) {
                    byte[] bArr5 = this.f20551d;
                    int i7 = this.f20554g;
                    this.f20554g = i7 + 1;
                    zzkt.m23213a(bArr5, i7, (byte) i6);
                    return;
                }
                byte[] bArr6 = this.f20551d;
                int i8 = this.f20554g;
                this.f20554g = i8 + 1;
                zzkt.m23213a(bArr6, i8, (byte) (i6 | 128));
                int i9 = i6 >>> 7;
                if ((i9 & (-128)) == 0) {
                    byte[] bArr7 = this.f20551d;
                    int i10 = this.f20554g;
                    this.f20554g = i10 + 1;
                    zzkt.m23213a(bArr7, i10, (byte) i9);
                    return;
                }
                byte[] bArr8 = this.f20551d;
                int i11 = this.f20554g;
                this.f20554g = i11 + 1;
                zzkt.m23213a(bArr8, i11, (byte) (i9 | 128));
                int i12 = i9 >>> 7;
                if ((i12 & (-128)) == 0) {
                    byte[] bArr9 = this.f20551d;
                    int i13 = this.f20554g;
                    this.f20554g = i13 + 1;
                    zzkt.m23213a(bArr9, i13, (byte) i12);
                    return;
                }
                byte[] bArr10 = this.f20551d;
                int i14 = this.f20554g;
                this.f20554g = i14 + 1;
                zzkt.m23213a(bArr10, i14, (byte) (i12 | 128));
                byte[] bArr11 = this.f20551d;
                int i15 = this.f20554g;
                this.f20554g = i15 + 1;
                zzkt.m23213a(bArr11, i15, (byte) (i12 >>> 7));
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23642a(zzgm zzgmVar) throws IOException {
            mo23638b(zzgmVar.mo23767b());
            zzgmVar.mo23769a(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23646a(int i, zzjg zzjgVar, zzjv zzjvVar) throws IOException {
            mo23650a(i, 2);
            zzgd zzgdVar = (zzgd) zzjgVar;
            int i2 = zzgdVar.mo23574i();
            if (i2 == -1) {
                i2 = zzjvVar.mo23391d(zzgdVar);
                zzgdVar.mo23583a(i2);
            }
            mo23638b(i2);
            zzjvVar.mo23398a((zzjv) zzjgVar, (zzlk) this.f20550c);
        }

        /* renamed from: c */
        public final void m23631c(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.f20551d, this.f20554g, i2);
                this.f20554g += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20554g), Integer.valueOf(this.f20553f), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23647a(int i, zzjg zzjgVar) throws IOException {
            mo23650a(1, 3);
            mo23634c(2, i);
            mo23650a(3, 2);
            mo23641a(zzjgVar);
            mo23650a(1, 4);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23641a(zzjg zzjgVar) throws IOException {
            mo23638b(zzjgVar.mo23464e());
            zzjgVar.mo23466a(this);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23652a(byte b) throws IOException {
            try {
                byte[] bArr = this.f20551d;
                int i = this.f20554g;
                this.f20554g = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20554g), Integer.valueOf(this.f20553f), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23651a(int i) throws IOException {
            if (i >= 0) {
                mo23638b(i);
            } else {
                mo23643a(i);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23643a(long j) throws IOException {
            if (!zzhf.f20549b || mo23653a() < 10) {
                while ((j & (-128)) != 0) {
                    try {
                        byte[] bArr = this.f20551d;
                        int i = this.f20554g;
                        this.f20554g = i + 1;
                        bArr[i] = (byte) ((((int) j) & 127) | 128);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new zza(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f20554g), Integer.valueOf(this.f20553f), 1), e);
                    }
                }
                byte[] bArr2 = this.f20551d;
                int i2 = this.f20554g;
                this.f20554g = i2 + 1;
                bArr2[i2] = (byte) j;
                return;
            }
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.f20551d;
                int i3 = this.f20554g;
                this.f20554g = i3 + 1;
                zzkt.m23213a(bArr3, i3, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            byte[] bArr4 = this.f20551d;
            int i4 = this.f20554g;
            this.f20554g = i4 + 1;
            zzkt.m23213a(bArr4, i4, (byte) j);
        }

        @Override // com.google.android.gms.internal.measurement.zzgn
        /* renamed from: a */
        public final void mo23639a(byte[] bArr, int i, int i2) throws IOException {
            m23631c(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final void mo23640a(String str) throws IOException {
            int i = this.f20554g;
            try {
                int g = zzhf.m23670g(str.length() * 3);
                int g2 = zzhf.m23670g(str.length());
                if (g2 == g) {
                    this.f20554g = i + g2;
                    int a = zzkw.m23168a(str, this.f20551d, this.f20554g, mo23653a());
                    this.f20554g = i;
                    mo23638b((a - i) - g2);
                    this.f20554g = a;
                    return;
                }
                mo23638b(zzkw.m23169a(str));
                this.f20554g = zzkw.m23168a(str, this.f20551d, this.f20554g, mo23653a());
            } catch (zzkz e) {
                this.f20554g = i;
                m23706a(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zza(e2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzhf
        /* renamed from: a */
        public final int mo23653a() {
            return this.f20553f - this.f20554g;
        }
    }

    public zzhf() {
    }

    /* renamed from: a */
    public static zzhf m23704a(byte[] bArr) {
        return new zzb(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public static int m23702b(double d) {
        return 8;
    }

    /* renamed from: b */
    public static int m23701b(float f) {
        return 4;
    }

    /* renamed from: b */
    public static int m23688b(boolean z) {
        return 1;
    }

    /* renamed from: e */
    public static int m23676e(int i, long j) {
        return m23670g(i << 3) + m23675e(j);
    }

    /* renamed from: e */
    public static int m23675e(long j) {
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

    /* renamed from: f */
    public static int m23673f(int i, int i2) {
        return m23670g(i << 3) + m23674f(i2);
    }

    /* renamed from: g */
    public static int m23670g(int i) {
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
    public static int m23669g(int i, int i2) {
        return m23670g(i << 3) + m23670g(i2);
    }

    /* renamed from: g */
    public static int m23667g(long j) {
        return 8;
    }

    /* renamed from: h */
    public static int m23665h(int i, int i2) {
        return m23670g(i << 3) + m23670g(m23654m(i2));
    }

    /* renamed from: h */
    public static int m23663h(long j) {
        return 8;
    }

    /* renamed from: i */
    public static int m23662i(int i) {
        return 4;
    }

    /* renamed from: i */
    public static int m23661i(int i, int i2) {
        return m23670g(i << 3) + 4;
    }

    /* renamed from: i */
    public static long m23660i(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* renamed from: j */
    public static int m23659j(int i) {
        return 4;
    }

    /* renamed from: j */
    public static int m23658j(int i, int i2) {
        return m23670g(i << 3) + 4;
    }

    /* renamed from: k */
    public static int m23656k(int i, int i2) {
        return m23670g(i << 3) + m23674f(i2);
    }

    @Deprecated
    /* renamed from: l */
    public static int m23655l(int i) {
        return m23670g(i);
    }

    /* renamed from: m */
    public static int m23654m(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: a */
    public abstract int mo23653a();

    /* renamed from: a */
    public abstract void mo23652a(byte b) throws IOException;

    /* renamed from: a */
    public abstract void mo23651a(int i) throws IOException;

    /* renamed from: a */
    public abstract void mo23650a(int i, int i2) throws IOException;

    /* renamed from: a */
    public abstract void mo23649a(int i, long j) throws IOException;

    /* renamed from: a */
    public abstract void mo23648a(int i, zzgm zzgmVar) throws IOException;

    /* renamed from: a */
    public abstract void mo23647a(int i, zzjg zzjgVar) throws IOException;

    /* renamed from: a */
    public abstract void mo23646a(int i, zzjg zzjgVar, zzjv zzjvVar) throws IOException;

    /* renamed from: a */
    public abstract void mo23645a(int i, String str) throws IOException;

    /* renamed from: a */
    public abstract void mo23644a(int i, boolean z) throws IOException;

    /* renamed from: a */
    public abstract void mo23643a(long j) throws IOException;

    /* renamed from: a */
    public abstract void mo23642a(zzgm zzgmVar) throws IOException;

    /* renamed from: a */
    public abstract void mo23641a(zzjg zzjgVar) throws IOException;

    /* renamed from: a */
    public abstract void mo23640a(String str) throws IOException;

    /* renamed from: b */
    public abstract void mo23638b(int i) throws IOException;

    /* renamed from: b */
    public abstract void mo23637b(int i, int i2) throws IOException;

    /* renamed from: b */
    public final void m23698b(int i, long j) throws IOException {
        mo23649a(i, m23660i(j));
    }

    /* renamed from: b */
    public abstract void mo23636b(int i, zzgm zzgmVar) throws IOException;

    /* renamed from: b */
    public abstract void mo23635b(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: c */
    public final void m23685c(int i) throws IOException {
        mo23638b(m23654m(i));
    }

    /* renamed from: c */
    public abstract void mo23634c(int i, int i2) throws IOException;

    /* renamed from: c */
    public abstract void mo23633c(int i, long j) throws IOException;

    /* renamed from: c */
    public abstract void mo23632c(long j) throws IOException;

    /* renamed from: d */
    public abstract void mo23630d(int i) throws IOException;

    /* renamed from: d */
    public final void m23681d(int i, int i2) throws IOException {
        mo23634c(i, m23654m(i2));
    }

    /* renamed from: e */
    public abstract void mo23629e(int i, int i2) throws IOException;

    /* renamed from: c */
    public static int m23684c(int i, zzgm zzgmVar) {
        int g = m23670g(i << 3);
        int b = zzgmVar.mo23767b();
        return g + m23670g(b) + b;
    }

    /* renamed from: d */
    public static int m23680d(int i, long j) {
        return m23670g(i << 3) + m23675e(j);
    }

    /* renamed from: b */
    public final void m23692b(long j) throws IOException {
        mo23643a(m23660i(j));
    }

    /* renamed from: b */
    public static int m23699b(int i, float f) {
        return m23670g(i << 3) + 4;
    }

    /* renamed from: e */
    public static int m23677e(int i) {
        return m23670g(i << 3);
    }

    /* renamed from: f */
    public static int m23672f(int i, long j) {
        return m23670g(i << 3) + m23675e(m23660i(j));
    }

    /* renamed from: g */
    public static int m23668g(int i, long j) {
        return m23670g(i << 3) + 8;
    }

    /* renamed from: h */
    public static int m23664h(int i, long j) {
        return m23670g(i << 3) + 8;
    }

    /* renamed from: k */
    public static int m23657k(int i) {
        return m23674f(i);
    }

    /* renamed from: a */
    public final void m23710a(int i, float f) throws IOException {
        mo23629e(i, Float.floatToRawIntBits(f));
    }

    /* renamed from: b */
    public static int m23700b(int i, double d) {
        return m23670g(i << 3) + 8;
    }

    /* renamed from: d */
    public static int m23679d(int i, zzgm zzgmVar) {
        return (m23670g(8) << 1) + m23669g(2, i) + m23684c(3, zzgmVar);
    }

    /* renamed from: h */
    public static int m23666h(int i) {
        return m23670g(m23654m(i));
    }

    /* renamed from: a */
    public final void m23711a(int i, double d) throws IOException {
        mo23633c(i, Double.doubleToRawLongBits(d));
    }

    /* renamed from: b */
    public static int m23693b(int i, boolean z) {
        return m23670g(i << 3) + 1;
    }

    @Deprecated
    /* renamed from: c */
    public static int m23683c(int i, zzjg zzjgVar, zzjv zzjvVar) {
        int g = m23670g(i << 3) << 1;
        zzgd zzgdVar = (zzgd) zzjgVar;
        int i2 = zzgdVar.mo23574i();
        if (i2 == -1) {
            i2 = zzjvVar.mo23391d(zzgdVar);
            zzgdVar.mo23583a(i2);
        }
        return g + i2;
    }

    /* renamed from: f */
    public static int m23674f(int i) {
        if (i >= 0) {
            return m23670g(i);
        }
        return 10;
    }

    /* renamed from: a */
    public final void m23712a(float f) throws IOException {
        mo23630d(Float.floatToRawIntBits(f));
    }

    /* renamed from: b */
    public static int m23694b(int i, String str) {
        return m23670g(i << 3) + m23689b(str);
    }

    /* renamed from: f */
    public static int m23671f(long j) {
        return m23675e(m23660i(j));
    }

    /* renamed from: a */
    public final void m23713a(double d) throws IOException {
        mo23632c(Double.doubleToRawLongBits(d));
    }

    /* renamed from: d */
    public static int m23678d(long j) {
        return m23675e(j);
    }

    /* renamed from: a */
    public final void m23705a(boolean z) throws IOException {
        mo23652a(z ? (byte) 1 : (byte) 0);
    }

    /* renamed from: a */
    public static int m23709a(int i, zzil zzilVar) {
        int g = m23670g(i << 3);
        int a = zzilVar.m23514a();
        return g + m23670g(a) + a;
    }

    /* renamed from: b */
    public static int m23695b(int i, zzjg zzjgVar, zzjv zzjvVar) {
        return m23670g(i << 3) + m23707a(zzjgVar, zzjvVar);
    }

    /* renamed from: b */
    public static int m23696b(int i, zzjg zzjgVar) {
        return (m23670g(8) << 1) + m23669g(2, i) + m23670g(24) + m23690b(zzjgVar);
    }

    @Deprecated
    /* renamed from: c */
    public static int m23682c(zzjg zzjgVar) {
        return zzjgVar.mo23464e();
    }

    /* renamed from: a */
    public static int m23708a(zzil zzilVar) {
        int a = zzilVar.m23514a();
        return m23670g(a) + a;
    }

    /* renamed from: a */
    public static int m23707a(zzjg zzjgVar, zzjv zzjvVar) {
        zzgd zzgdVar = (zzgd) zzjgVar;
        int i = zzgdVar.mo23574i();
        if (i == -1) {
            i = zzjvVar.mo23391d(zzgdVar);
            zzgdVar.mo23583a(i);
        }
        return m23670g(i) + i;
    }

    /* renamed from: b */
    public static int m23697b(int i, zzil zzilVar) {
        return (m23670g(8) << 1) + m23669g(2, i) + m23709a(3, zzilVar);
    }

    /* renamed from: b */
    public static int m23689b(String str) {
        int i;
        try {
            i = zzkw.m23169a(str);
        } catch (zzkz unused) {
            i = str.getBytes(zzhx.f20664a).length;
        }
        return m23670g(i) + i;
    }

    /* renamed from: a */
    public final void m23706a(String str, zzkz zzkzVar) throws IOException {
        f20548a.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzkzVar);
        byte[] bytes = str.getBytes(zzhx.f20664a);
        try {
            mo23638b(bytes.length);
            mo23639a(bytes, 0, bytes.length);
        } catch (zza e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new zza(e2);
        }
    }

    /* renamed from: b */
    public static int m23691b(zzgm zzgmVar) {
        int b = zzgmVar.mo23767b();
        return m23670g(b) + b;
    }

    /* renamed from: b */
    public static int m23687b(byte[] bArr) {
        int length = bArr.length;
        return m23670g(length) + length;
    }

    /* renamed from: b */
    public static int m23690b(zzjg zzjgVar) {
        int e = zzjgVar.mo23464e();
        return m23670g(e) + e;
    }

    /* renamed from: b */
    public final void m23703b() {
        if (mo23653a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }
}
