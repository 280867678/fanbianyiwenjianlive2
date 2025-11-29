package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.TsUtil */
/* loaded from: classes.dex */
public final class TsUtil {
    /* renamed from: a */
    public static boolean m28738a(byte[] bArr, int i, int i2, int i3) {
        int i4 = 0;
        for (int i5 = -4; i5 <= 4; i5++) {
            int i6 = (i5 * 188) + i3;
            if (i6 < i || i6 >= i2 || bArr[i6] != 71) {
                i4 = 0;
            } else {
                i4++;
                if (i4 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static int m28739a(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    /* renamed from: a */
    public static long m28741a(ParsableByteArray parsableByteArray, int i, int i2) {
        parsableByteArray.m25499f(i);
        if (parsableByteArray.m25516a() < 5) {
            return -9223372036854775807L;
        }
        int j = parsableByteArray.m25494j();
        if ((8388608 & j) != 0 || ((2096896 & j) >> 8) != i2) {
            return -9223372036854775807L;
        }
        boolean z = true;
        if (((j & 32) != 0) && parsableByteArray.m25481w() >= 7 && parsableByteArray.m25516a() >= 7) {
            if ((parsableByteArray.m25481w() & 16) != 16) {
                z = false;
            }
            if (z) {
                byte[] bArr = new byte[6];
                parsableByteArray.m25509a(bArr, 0, bArr.length);
                return m28740a(bArr);
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public static long m28740a(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
