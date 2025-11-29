package com.google.zxing.p227b.p228a;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Map;

/* compiled from: Decoder.java */
/* renamed from: com.google.zxing.b.a.c */
/* loaded from: classes.dex */
public final class C4261c {

    /* renamed from: a */
    private static final int f23721a = 0;

    /* renamed from: b */
    private static final int f23722b = 1;

    /* renamed from: c */
    private static final int f23723c = 2;

    /* renamed from: d */
    private final ReedSolomonDecoder f23724d = new ReedSolomonDecoder(GenericGF.f23922h);

    /* renamed from: a */
    public DecoderResult m13318a(BitMatrix bVar) throws ChecksumException, FormatException {
        return m13317a(bVar, null);
    }

    /* renamed from: a */
    public DecoderResult m13317a(BitMatrix bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        byte[] bArr;
        byte[] a = new BitMatrixParser(bVar).m13328a();
        m13316a(a, 0, 10, 10, 0);
        int i = a[0] & 15;
        switch (i) {
            case 2:
            case 3:
            case 4:
                m13316a(a, 20, 84, 40, 1);
                m13316a(a, 20, 84, 40, 2);
                bArr = new byte[94];
                break;
            case 5:
                m13316a(a, 20, 68, 56, 1);
                m13316a(a, 20, 68, 56, 2);
                bArr = new byte[78];
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        System.arraycopy(a, 0, bArr, 0, 10);
        System.arraycopy(a, 20, bArr, 10, bArr.length - 10);
        return DecodedBitStreamParser.m13325a(bArr, i);
    }

    /* renamed from: a */
    private void m13316a(byte[] bArr, int i, int i2, int i3, int i4) throws ChecksumException {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & 255;
            }
        }
        try {
            this.f23724d.m13017a(iArr, i3 / i6);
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
