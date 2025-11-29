package com.google.android.gms.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class zzffg extends zzfer {
    private static final Logger logger = Logger.getLogger(zzffg.class.getName());
    private static final boolean zzpfz = zzfiq.zzczx();
    zzffi zzpga;

    static abstract class zza extends zzffg {
        final byte[] buffer;
        final int limit;
        int position;
        int zzpgb;

        zza(int i) {
            super();
            if (i >= 0) {
                this.buffer = new byte[Math.max(i, 20)];
                this.limit = this.buffer.length;
                return;
            }
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }

        /* access modifiers changed from: package-private */
        public final void zzah(int i, int i2) {
            zzlq((i << 3) | i2);
        }

        /* access modifiers changed from: package-private */
        public final void zzc(byte b) {
            byte[] bArr = this.buffer;
            int i = this.position;
            this.position = i + 1;
            bArr[i] = b;
            this.zzpgb++;
        }

        @Override // com.google.android.gms.internal.zzffg
        public final int zzcws() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        /* access modifiers changed from: package-private */
        public final void zzdc(long j) {
            int i;
            if (zzffg.zzpfz) {
                long j2 = (long) this.position;
                while ((j & -128) != 0) {
                    byte[] bArr = this.buffer;
                    int i2 = this.position;
                    this.position = i2 + 1;
                    zzfiq.zza(bArr, (long) i2, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i3 = this.position;
                this.position = i3 + 1;
                zzfiq.zza(bArr2, (long) i3, (byte) ((int) j));
                i = this.zzpgb + ((int) (((long) this.position) - j2));
            } else {
                while ((j & -128) != 0) {
                    byte[] bArr3 = this.buffer;
                    int i4 = this.position;
                    this.position = i4 + 1;
                    bArr3[i4] = (byte) ((((int) j) & 127) | 128);
                    this.zzpgb++;
                    j >>>= 7;
                }
                byte[] bArr4 = this.buffer;
                int i5 = this.position;
                this.position = i5 + 1;
                bArr4[i5] = (byte) ((int) j);
                i = this.zzpgb + 1;
            }
            this.zzpgb = i;
        }

        /* access modifiers changed from: package-private */
        public final void zzdd(long j) {
            byte[] bArr = this.buffer;
            int i = this.position;
            this.position = i + 1;
            bArr[i] = (byte) ((int) (j & 255));
            int i2 = this.position;
            this.position = i2 + 1;
            bArr[i2] = (byte) ((int) ((j >> 8) & 255));
            int i3 = this.position;
            this.position = i3 + 1;
            bArr[i3] = (byte) ((int) ((j >> 16) & 255));
            int i4 = this.position;
            this.position = i4 + 1;
            bArr[i4] = (byte) ((int) (255 & (j >> 24)));
            int i5 = this.position;
            this.position = i5 + 1;
            bArr[i5] = (byte) ((int) (j >> 32));
            int i6 = this.position;
            this.position = i6 + 1;
            bArr[i6] = (byte) ((int) (j >> 40));
            int i7 = this.position;
            this.position = i7 + 1;
            bArr[i7] = (byte) ((int) (j >> 48));
            int i8 = this.position;
            this.position = i8 + 1;
            bArr[i8] = (byte) ((int) (j >> 56));
            this.zzpgb += 8;
        }

        /* access modifiers changed from: package-private */
        public final void zzlq(int i) {
            if (zzffg.zzpfz) {
                long j = (long) this.position;
                while ((i & -128) != 0) {
                    byte[] bArr = this.buffer;
                    int i2 = this.position;
                    this.position = i2 + 1;
                    zzfiq.zza(bArr, (long) i2, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i3 = this.position;
                this.position = i3 + 1;
                zzfiq.zza(bArr2, (long) i3, (byte) i);
                this.zzpgb += (int) (((long) this.position) - j);
                return;
            }
            while ((i & -128) != 0) {
                byte[] bArr3 = this.buffer;
                int i4 = this.position;
                this.position = i4 + 1;
                bArr3[i4] = (byte) ((i & 127) | 128);
                this.zzpgb++;
                i >>>= 7;
            }
            byte[] bArr4 = this.buffer;
            int i5 = this.position;
            this.position = i5 + 1;
            bArr4[i5] = (byte) i;
            this.zzpgb++;
        }

        /* access modifiers changed from: package-private */
        public final void zzlr(int i) {
            byte[] bArr = this.buffer;
            int i2 = this.position;
            this.position = i2 + 1;
            bArr[i2] = (byte) i;
            int i3 = this.position;
            this.position = i3 + 1;
            bArr[i3] = (byte) (i >> 8);
            int i4 = this.position;
            this.position = i4 + 1;
            bArr[i4] = (byte) (i >> 16);
            int i5 = this.position;
            this.position = i5 + 1;
            bArr[i5] = i >> 24;
            this.zzpgb += 4;
        }
    }

    /* access modifiers changed from: package-private */
    public static class zzb extends zzffg {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        zzb(byte[] bArr, int i, int i2) {
            super();
            if (bArr != null) {
                int i3 = i + i2;
                if ((i | i2 | (bArr.length - i3)) >= 0) {
                    this.buffer = bArr;
                    this.offset = i;
                    this.position = i;
                    this.limit = i3;
                    return;
                }
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            throw new NullPointerException("buffer");
        }

        @Override // com.google.android.gms.internal.zzffg
        public void flush() {
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.buffer, this.position, i2);
                this.position += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zza(int i, long j) throws IOException {
            zzz(i, 0);
            zzct(j);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zza(int i, zzfes zzfes) throws IOException {
            zzz(i, 2);
            zzay(zzfes);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zza(int i, zzfhe zzfhe) throws IOException {
            zzz(i, 2);
            zze(zzfhe);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzaa(int i, int i2) throws IOException {
            zzz(i, 0);
            zzlc(i2);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzab(int i, int i2) throws IOException {
            zzz(i, 0);
            zzld(i2);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzac(int i, int i2) throws IOException {
            zzz(i, 5);
            zzlf(i2);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzay(zzfes zzfes) throws IOException {
            zzld(zzfes.size());
            zzfes.zza(this);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzb(byte b) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i = this.position;
                this.position = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzb(int i, long j) throws IOException {
            zzz(i, 1);
            zzcv(j);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzb(int i, zzfes zzfes) throws IOException {
            zzz(1, 3);
            zzab(2, i);
            zza(3, zzfes);
            zzz(1, 4);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzb(int i, zzfhe zzfhe) throws IOException {
            zzz(1, 3);
            zzab(2, i);
            zza(3, zzfhe);
            zzz(1, 4);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzct(long j) throws IOException {
            if (!zzffg.zzpfz || zzcws() < 10) {
                while ((j & -128) != 0) {
                    byte[] bArr = this.buffer;
                    int i = this.position;
                    this.position = i + 1;
                    bArr[i] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                }
                try {
                    byte[] bArr2 = this.buffer;
                    int i2 = this.position;
                    this.position = i2 + 1;
                    bArr2[i2] = (byte) ((int) j);
                } catch (IndexOutOfBoundsException e) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
                }
            } else {
                while ((j & -128) != 0) {
                    byte[] bArr3 = this.buffer;
                    int i3 = this.position;
                    this.position = i3 + 1;
                    zzfiq.zza(bArr3, (long) i3, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr4 = this.buffer;
                int i4 = this.position;
                this.position = i4 + 1;
                zzfiq.zza(bArr4, (long) i4, (byte) ((int) j));
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzcv(long j) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i = this.position;
                this.position = i + 1;
                bArr[i] = (byte) ((int) j);
                byte[] bArr2 = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                bArr2[i2] = (byte) ((int) (j >> 8));
                byte[] bArr3 = this.buffer;
                int i3 = this.position;
                this.position = i3 + 1;
                bArr3[i3] = (byte) ((int) (j >> 16));
                byte[] bArr4 = this.buffer;
                int i4 = this.position;
                this.position = i4 + 1;
                bArr4[i4] = (byte) ((int) (j >> 24));
                byte[] bArr5 = this.buffer;
                int i5 = this.position;
                this.position = i5 + 1;
                bArr5[i5] = (byte) ((int) (j >> 32));
                byte[] bArr6 = this.buffer;
                int i6 = this.position;
                this.position = i6 + 1;
                bArr6[i6] = (byte) ((int) (j >> 40));
                byte[] bArr7 = this.buffer;
                int i7 = this.position;
                this.position = i7 + 1;
                bArr7[i7] = (byte) ((int) (j >> 48));
                byte[] bArr8 = this.buffer;
                int i8 = this.position;
                this.position = i8 + 1;
                bArr8[i8] = (byte) ((int) (j >> 56));
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final int zzcws() {
            return this.limit - this.position;
        }

        @Override // com.google.android.gms.internal.zzfer
        public final void zzd(byte[] bArr, int i, int i2) throws IOException {
            write(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zze(zzfhe zzfhe) throws IOException {
            zzld(zzfhe.zzho());
            zzfhe.zza(this);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzi(byte[] bArr, int i, int i2) throws IOException {
            zzld(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzl(int i, boolean z) throws IOException {
            zzz(i, 0);
            zzb(z ? (byte) 1 : 0);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzlc(int i) throws IOException {
            if (i >= 0) {
                zzld(i);
            } else {
                zzct((long) i);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzld(int i) throws IOException {
            if (!zzffg.zzpfz || zzcws() < 10) {
                while ((i & -128) != 0) {
                    byte[] bArr = this.buffer;
                    int i2 = this.position;
                    this.position = i2 + 1;
                    bArr[i2] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                }
                try {
                    byte[] bArr2 = this.buffer;
                    int i3 = this.position;
                    this.position = i3 + 1;
                    bArr2[i3] = (byte) i;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
                }
            } else {
                while ((i & -128) != 0) {
                    byte[] bArr3 = this.buffer;
                    int i4 = this.position;
                    this.position = i4 + 1;
                    zzfiq.zza(bArr3, (long) i4, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                byte[] bArr4 = this.buffer;
                int i5 = this.position;
                this.position = i5 + 1;
                zzfiq.zza(bArr4, (long) i5, (byte) i);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzlf(int i) throws IOException {
            try {
                byte[] bArr = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                bArr[i2] = (byte) i;
                byte[] bArr2 = this.buffer;
                int i3 = this.position;
                this.position = i3 + 1;
                bArr2[i3] = (byte) (i >> 8);
                byte[] bArr3 = this.buffer;
                int i4 = this.position;
                this.position = i4 + 1;
                bArr3[i4] = (byte) (i >> 16);
                byte[] bArr4 = this.buffer;
                int i5 = this.position;
                this.position = i5 + 1;
                bArr4[i5] = i >> 24;
            } catch (IndexOutOfBoundsException e) {
                throw new zzc(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.position), Integer.valueOf(this.limit), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzn(int i, String str) throws IOException {
            zzz(i, 2);
            zzts(str);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzts(String str) throws IOException {
            int i = this.position;
            try {
                int zzli = zzli(str.length() * 3);
                int zzli2 = zzli(str.length());
                if (zzli2 == zzli) {
                    this.position = i + zzli2;
                    int zza = zzfis.zza(str, this.buffer, this.position, zzcws());
                    this.position = i;
                    zzld((zza - i) - zzli2);
                    this.position = zza;
                    return;
                }
                zzld(zzfis.zzd(str));
                this.position = zzfis.zza(str, this.buffer, this.position, zzcws());
            } catch (zzfiv e) {
                this.position = i;
                zza(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzc(e2);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzz(int i, int i2) throws IOException {
            zzld((i << 3) | i2);
        }
    }

    public static class zzc extends IOException {
        zzc() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        zzc(String str, Throwable th) {
            super(r3.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(r3) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th);
            String valueOf = String.valueOf(str);
        }

        zzc(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* access modifiers changed from: package-private */
    public static final class zzd extends zza {
        private final OutputStream out;

        zzd(OutputStream outputStream, int i) {
            super(i);
            if (outputStream != null) {
                this.out = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }

        private final void doFlush() throws IOException {
            this.out.write(this.buffer, 0, this.position);
            this.position = 0;
        }

        private final void zzls(int i) throws IOException {
            if (this.limit - this.position < i) {
                doFlush();
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void flush() throws IOException {
            if (this.position > 0) {
                doFlush();
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            if (this.limit - this.position >= i2) {
                System.arraycopy(bArr, i, this.buffer, this.position, i2);
                this.position += i2;
            } else {
                int i3 = this.limit - this.position;
                System.arraycopy(bArr, i, this.buffer, this.position, i3);
                int i4 = i + i3;
                i2 -= i3;
                this.position = this.limit;
                this.zzpgb += i3;
                doFlush();
                if (i2 <= this.limit) {
                    System.arraycopy(bArr, i4, this.buffer, 0, i2);
                    this.position = i2;
                } else {
                    this.out.write(bArr, i4, i2);
                }
            }
            this.zzpgb += i2;
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zza(int i, long j) throws IOException {
            zzls(20);
            zzah(i, 0);
            zzdc(j);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zza(int i, zzfes zzfes) throws IOException {
            zzz(i, 2);
            zzay(zzfes);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zza(int i, zzfhe zzfhe) throws IOException {
            zzz(i, 2);
            zze(zzfhe);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzaa(int i, int i2) throws IOException {
            zzls(20);
            zzah(i, 0);
            if (i2 >= 0) {
                zzlq(i2);
            } else {
                zzdc((long) i2);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzab(int i, int i2) throws IOException {
            zzls(20);
            zzah(i, 0);
            zzlq(i2);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzac(int i, int i2) throws IOException {
            zzls(14);
            zzah(i, 5);
            zzlr(i2);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzay(zzfes zzfes) throws IOException {
            zzld(zzfes.size());
            zzfes.zza(this);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzb(byte b) throws IOException {
            if (this.position == this.limit) {
                doFlush();
            }
            zzc(b);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzb(int i, long j) throws IOException {
            zzls(18);
            zzah(i, 1);
            zzdd(j);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzb(int i, zzfes zzfes) throws IOException {
            zzz(1, 3);
            zzab(2, i);
            zza(3, zzfes);
            zzz(1, 4);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzb(int i, zzfhe zzfhe) throws IOException {
            zzz(1, 3);
            zzab(2, i);
            zza(3, zzfhe);
            zzz(1, 4);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzct(long j) throws IOException {
            zzls(10);
            zzdc(j);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzcv(long j) throws IOException {
            zzls(8);
            zzdd(j);
        }

        @Override // com.google.android.gms.internal.zzfer
        public final void zzd(byte[] bArr, int i, int i2) throws IOException {
            write(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zze(zzfhe zzfhe) throws IOException {
            zzld(zzfhe.zzho());
            zzfhe.zza(this);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzi(byte[] bArr, int i, int i2) throws IOException {
            zzld(i2);
            write(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzl(int i, boolean z) throws IOException {
            zzls(11);
            zzah(i, 0);
            zzc(z ? (byte) 1 : 0);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzlc(int i) throws IOException {
            if (i >= 0) {
                zzld(i);
            } else {
                zzct((long) i);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzld(int i) throws IOException {
            zzls(10);
            zzlq(i);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzlf(int i) throws IOException {
            zzls(4);
            zzlr(i);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzn(int i, String str) throws IOException {
            zzz(i, 2);
            zzts(str);
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzts(String str) throws IOException {
            int i;
            try {
                int length = str.length() * 3;
                int zzli = zzli(length);
                int i2 = zzli + length;
                if (i2 > this.limit) {
                    byte[] bArr = new byte[length];
                    int zza = zzfis.zza(str, bArr, 0, length);
                    zzld(zza);
                    zzd(bArr, 0, zza);
                    return;
                }
                if (i2 > this.limit - this.position) {
                    doFlush();
                }
                int zzli2 = zzli(str.length());
                int i3 = this.position;
                if (zzli2 == zzli) {
                    try {
                        this.position = i3 + zzli2;
                        int zza2 = zzfis.zza(str, this.buffer, this.position, this.limit - this.position);
                        this.position = i3;
                        i = (zza2 - i3) - zzli2;
                        zzlq(i);
                        this.position = zza2;
                    } catch (zzfiv e) {
                        this.zzpgb -= this.position - i3;
                        this.position = i3;
                        throw e;
                    } catch (ArrayIndexOutOfBoundsException e2) {
                        throw new zzc(e2);
                    }
                } else {
                    i = zzfis.zzd(str);
                    zzlq(i);
                    this.position = zzfis.zza(str, this.buffer, this.position, i);
                }
                this.zzpgb += i;
            } catch (zzfiv e3) {
                zza(str, e3);
            }
        }

        @Override // com.google.android.gms.internal.zzffg
        public final void zzz(int i, int i2) throws IOException {
            zzld((i << 3) | i2);
        }
    }

    private zzffg() {
    }

    public static int zza(int i, zzfgk zzfgk) {
        int zzlg = zzlg(i);
        int zzho = zzfgk.zzho();
        return zzlg + zzli(zzho) + zzho;
    }

    public static int zza(zzfgk zzfgk) {
        int zzho = zzfgk.zzho();
        return zzli(zzho) + zzho;
    }

    public static int zzad(int i, int i2) {
        return zzlg(i) + zzlh(i2);
    }

    public static int zzae(int i, int i2) {
        return zzlg(i) + zzli(i2);
    }

    public static int zzaf(int i, int i2) {
        return zzlg(i) + 4;
    }

    public static int zzag(int i, int i2) {
        return zzlg(i) + zzlh(i2);
    }

    public static int zzaz(zzfes zzfes) {
        int size = zzfes.size();
        return zzli(size) + size;
    }

    public static int zzb(int i, double d) {
        return zzlg(i) + 8;
    }

    public static int zzb(int i, zzfgk zzfgk) {
        return (zzlg(1) << 1) + zzae(2, i) + zza(3, zzfgk);
    }

    public static zzffg zzb(OutputStream outputStream, int i) {
        return new zzd(outputStream, i);
    }

    public static zzffg zzbc(byte[] bArr) {
        return zzh(bArr, 0, bArr.length);
    }

    public static int zzbd(byte[] bArr) {
        int length = bArr.length;
        return zzli(length) + length;
    }

    public static int zzc(int i, long j) {
        return zzlg(i) + zzcx(j);
    }

    public static int zzc(int i, zzfes zzfes) {
        int zzlg = zzlg(i);
        int size = zzfes.size();
        return zzlg + zzli(size) + size;
    }

    public static int zzc(int i, zzfhe zzfhe) {
        return zzlg(i) + zzf(zzfhe);
    }

    public static int zzcw(long j) {
        return zzcx(j);
    }

    public static int zzcx(long j) {
        int i;
        if ((-128 & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if ((-34359738368L & j) != 0) {
            i = 6;
            j >>>= 28;
        } else {
            i = 2;
        }
        if ((-2097152 & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & -16384) != 0 ? i + 1 : i;
    }

    public static int zzcy(long j) {
        return zzcx(zzdb(j));
    }

    public static int zzcz(long j) {
        return 8;
    }

    public static int zzd(int i, long j) {
        return zzlg(i) + zzcx(j);
    }

    public static int zzd(int i, zzfes zzfes) {
        return (zzlg(1) << 1) + zzae(2, i) + zzc(3, zzfes);
    }

    public static int zzd(int i, zzfhe zzfhe) {
        return (zzlg(1) << 1) + zzae(2, i) + zzc(3, zzfhe);
    }

    public static int zzda(long j) {
        return 8;
    }

    private static long zzdb(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int zzde(boolean z) {
        return 1;
    }

    public static int zze(int i, long j) {
        return zzlg(i) + 8;
    }

    public static int zzf(zzfhe zzfhe) {
        int zzho = zzfhe.zzho();
        return zzli(zzho) + zzho;
    }

    public static int zzg(float f) {
        return 4;
    }

    @Deprecated
    public static int zzg(zzfhe zzfhe) {
        return zzfhe.zzho();
    }

    public static zzffg zzh(byte[] bArr, int i, int i2) {
        return new zzb(bArr, i, i2);
    }

    static int zzlb(int i) {
        if (i > 4096) {
            return 4096;
        }
        return i;
    }

    public static int zzlg(int i) {
        return zzli(i << 3);
    }

    public static int zzlh(int i) {
        if (i >= 0) {
            return zzli(i);
        }
        return 10;
    }

    public static int zzli(int i) {
        if ((i & -128) == 0) {
            return 1;
        }
        if ((i & -16384) == 0) {
            return 2;
        }
        if ((-2097152 & i) == 0) {
            return 3;
        }
        return (i & -268435456) == 0 ? 4 : 5;
    }

    public static int zzlj(int i) {
        return zzli(zzlo(i));
    }

    public static int zzlk(int i) {
        return 4;
    }

    public static int zzll(int i) {
        return 4;
    }

    public static int zzlm(int i) {
        return zzlh(i);
    }

    static int zzln(int i) {
        return zzli(i) + i;
    }

    private static int zzlo(int i) {
        return (i >> 31) ^ (i << 1);
    }

    @Deprecated
    public static int zzlp(int i) {
        return zzli(i);
    }

    public static int zzm(int i, boolean z) {
        return zzlg(i) + 1;
    }

    public static int zzo(double d) {
        return 8;
    }

    public static int zzo(int i, String str) {
        return zzlg(i) + zztt(str);
    }

    public static int zztt(String str) {
        int i;
        try {
            i = zzfis.zzd(str);
        } catch (zzfiv unused) {
            i = str.getBytes(zzffz.UTF_8).length;
        }
        return zzli(i) + i;
    }

    public abstract void flush() throws IOException;

    public abstract void write(byte[] bArr, int i, int i2) throws IOException;

    public final void zza(int i, double d) throws IOException {
        zzb(i, Double.doubleToRawLongBits(d));
    }

    public abstract void zza(int i, long j) throws IOException;

    public abstract void zza(int i, zzfes zzfes) throws IOException;

    public abstract void zza(int i, zzfhe zzfhe) throws IOException;

    /* access modifiers changed from: package-private */
    public final void zza(String str, zzfiv zzfiv) throws IOException {
        logger.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzfiv);
        byte[] bytes = str.getBytes(zzffz.UTF_8);
        try {
            zzld(bytes.length);
            zzd(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzc(e);
        } catch (zzc e2) {
            throw e2;
        }
    }

    public abstract void zzaa(int i, int i2) throws IOException;

    public abstract void zzab(int i, int i2) throws IOException;

    public abstract void zzac(int i, int i2) throws IOException;

    public abstract void zzay(zzfes zzfes) throws IOException;

    public abstract void zzb(byte b) throws IOException;

    public abstract void zzb(int i, long j) throws IOException;

    public abstract void zzb(int i, zzfes zzfes) throws IOException;

    public abstract void zzb(int i, zzfhe zzfhe) throws IOException;

    public abstract void zzct(long j) throws IOException;

    public final void zzcu(long j) throws IOException {
        zzct(zzdb(j));
    }

    public abstract void zzcv(long j) throws IOException;

    public abstract int zzcws();

    public final void zzcwt() {
        if (zzcws() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzdd(boolean z) throws IOException {
        zzb(z ? (byte) 1 : 0);
    }

    @Deprecated
    public final void zze(int i, zzfhe zzfhe) throws IOException {
        zzz(i, 3);
        zzfhe.zza(this);
        zzz(i, 4);
    }

    public abstract void zze(zzfhe zzfhe) throws IOException;

    public final void zzf(float f) throws IOException {
        zzlf(Float.floatToRawIntBits(f));
    }

    /* access modifiers changed from: package-private */
    public abstract void zzi(byte[] bArr, int i, int i2) throws IOException;

    public abstract void zzl(int i, boolean z) throws IOException;

    public abstract void zzlc(int i) throws IOException;

    public abstract void zzld(int i) throws IOException;

    public final void zzle(int i) throws IOException {
        zzld(zzlo(i));
    }

    public abstract void zzlf(int i) throws IOException;

    public final void zzn(double d) throws IOException {
        zzcv(Double.doubleToRawLongBits(d));
    }

    public abstract void zzn(int i, String str) throws IOException;

    public abstract void zzts(String str) throws IOException;

    public abstract void zzz(int i, int i2) throws IOException;
}
