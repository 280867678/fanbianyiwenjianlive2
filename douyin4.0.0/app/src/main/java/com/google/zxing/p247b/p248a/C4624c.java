package com.google.zxing.p247b.p248a;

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
/* loaded from: classes2.dex */
public final class C4624c {

    /* renamed from: a */
    private static final int f25747a = 0;

    /* renamed from: b */
    private static final int f25748b = 1;

    /* renamed from: c */
    private static final int f25749c = 2;

    /* renamed from: d */
    private final ReedSolomonDecoder f25750d = new ReedSolomonDecoder(GenericGF.f25948h);

    /* renamed from: a */
    public DecoderResult m15903a(BitMatrix bVar) throws ChecksumException, FormatException {
        return m15902a(bVar, null);
    }

    /* renamed from: a */
    public DecoderResult m15902a(BitMatrix bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        byte[] bArr;
        byte[] a = new BitMatrixParser(bVar).m15913a();
        m15901a(a, 0, 10, 10, 0);
        int i = a[0] & 15;
        switch (i) {
            case 2:
            case 3:
            case 4:
                m15901a(a, 20, 84, 40, 1);
                m15901a(a, 20, 84, 40, 2);
                bArr = new byte[94];
                break;
            case 5:
                m15901a(a, 20, 68, 56, 1);
                m15901a(a, 20, 68, 56, 2);
                bArr = new byte[78];
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        System.arraycopy(a, 0, bArr, 0, 10);
        System.arraycopy(a, 20, bArr, 10, bArr.length - 10);
        return DecodedBitStreamParser.m15910a(bArr, i);
    }

    /* renamed from: a */
    private void m15901a(byte[] bArr, int i, int i2, int i3, int i4) throws ChecksumException {
        int i5 = i2 + i3;
        int i6 = i4 == 0 ? 1 : 2;
        int[] iArr = new int[i5 / i6];
        for (int i7 = 0; i7 < i5; i7++) {
            if (i4 == 0 || i7 % 2 == i4 - 1) {
                iArr[i7 / i6] = bArr[i7 + i] & 255;
            }
        }
        try {
            this.f25750d.m15602a(iArr, i3 / i6);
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
