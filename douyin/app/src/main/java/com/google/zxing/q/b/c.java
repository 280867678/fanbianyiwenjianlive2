package com.google.zxing.q.b;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.b;
import com.google.zxing.common.d;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.common.reedsolomon.a;
import java.util.Map;

/* compiled from: Decoder.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: b  reason: collision with root package name */
    private static final int f7513b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7514c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f7515d = 2;

    /* renamed from: a  reason: collision with root package name */
    private final com.google.zxing.common.reedsolomon.c f7516a = new com.google.zxing.common.reedsolomon.c(a.o);

    public d a(b bVar) throws ChecksumException, FormatException {
        return a(bVar, null);
    }

    public d a(b bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        byte[] bArr;
        byte[] a2 = new a(bVar).a();
        a(a2, 0, 10, 10, 0);
        int i = a2[0] & 15;
        if (i == 2 || i == 3 || i == 4) {
            a(a2, 20, 84, 40, 1);
            a(a2, 20, 84, 40, 2);
            bArr = new byte[94];
        } else if (i == 5) {
            a(a2, 20, 68, 56, 1);
            a(a2, 20, 68, 56, 2);
            bArr = new byte[78];
        } else {
            throw FormatException.getFormatInstance();
        }
        System.arraycopy(a2, 0, bArr, 0, 10);
        System.arraycopy(a2, 20, bArr, 10, bArr.length - 10);
        return b.a(bArr, i);
    }

    private void a(byte[] bArr, int i, int i2, int i3, int i4) throws ChecksumException {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & 255;
            }
        }
        try {
            this.f7516a.a(iArr, i3 / i6);
            for (int i8 = 0; i8 < i2; i8++) {
                if (i4 == 0 || i8 % 2 == i4 - 1) {
                    bArr[i8 + i] = (byte) iArr[i8 / i6];
                }
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
