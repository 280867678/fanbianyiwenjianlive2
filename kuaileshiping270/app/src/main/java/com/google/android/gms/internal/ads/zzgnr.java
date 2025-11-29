package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public abstract class zzgnr {
    public static final String zzd(ByteBuffer byteBuffer, int i, int i2) throws zzgkx {
        if ((i | i2 | ((byteBuffer.limit() - i) - i2)) >= 0) {
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = byteBuffer.get(i);
                if (!zzgnq.zzd(b)) {
                    break;
                }
                i++;
                i4++;
                cArr[i4] = (char) b;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = byteBuffer.get(i);
                if (zzgnq.zzd(b2)) {
                    int i7 = i5 + 1;
                    cArr[i5] = (char) b2;
                    i = i6;
                    while (true) {
                        i5 = i7;
                        if (i < i3) {
                            byte b3 = byteBuffer.get(i);
                            if (!zzgnq.zzd(b3)) {
                                break;
                            }
                            i++;
                            i7 = i5 + 1;
                            cArr[i5] = (char) b3;
                        }
                    }
                } else if (zzgnq.zzf(b2)) {
                    if (i6 < i3) {
                        i = i6 + 1;
                        i5++;
                        zzgnq.zzc(b2, byteBuffer.get(i6), cArr, i5);
                    } else {
                        throw zzgkx.zzd();
                    }
                } else if (zzgnq.zze(b2)) {
                    if (i6 < i3 - 1) {
                        int i8 = i6 + 1;
                        i = i8 + 1;
                        i5++;
                        zzgnq.zzb(b2, byteBuffer.get(i6), byteBuffer.get(i8), cArr, i5);
                    } else {
                        throw zzgkx.zzd();
                    }
                } else if (i6 < i3 - 2) {
                    int i9 = i6 + 1;
                    int i10 = i9 + 1;
                    i = i10 + 1;
                    zzgnq.zza(b2, byteBuffer.get(i6), byteBuffer.get(i9), byteBuffer.get(i10), cArr, i5);
                    i5 += 2;
                } else {
                    throw zzgkx.zzd();
                }
            }
            return new String(cArr, 0, i5);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public abstract int zza(int i, byte[] bArr, int i2, int i3);

    public abstract String zzb(byte[] bArr, int i, int i2) throws zzgkx;

    public final boolean zzc(byte[] bArr, int i, int i2) {
        return zza(0, bArr, i, i2) == 0;
    }
}
