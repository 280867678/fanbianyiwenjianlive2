package com.google.zxing.datamatrix.p257a;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* compiled from: Decoder.java */
/* renamed from: com.google.zxing.datamatrix.a.d */
/* loaded from: classes2.dex */
public final class C4638d {

    /* renamed from: a */
    private final ReedSolomonDecoder f26187a = new ReedSolomonDecoder(GenericGF.f25946f);

    /* renamed from: a */
    public DecoderResult m15390a(boolean[][] zArr) throws FormatException, ChecksumException {
        return m15392a(BitMatrix.m15683a(zArr));
    }

    /* renamed from: a */
    public DecoderResult m15392a(BitMatrix bVar) throws FormatException, ChecksumException {
        C4634a aVar = new C4634a(bVar);
        DataBlock[] a = DataBlock.m15403a(aVar.m15410b(), aVar.m15414a());
        int i = 0;
        for (DataBlock bVar2 : a) {
            i += bVar2.m15404a();
        }
        byte[] bArr = new byte[i];
        int length = a.length;
        for (int i2 = 0; i2 < length; i2++) {
            DataBlock bVar3 = a[i2];
            byte[] b = bVar3.m15402b();
            int a2 = bVar3.m15404a();
            m15391a(b, a2);
            for (int i3 = 0; i3 < a2; i3++) {
                bArr[(i3 * length) + i2] = b[i3];
            }
        }
        return C4635c.m15396a(bArr);
    }

    /* renamed from: a */
    private void m15391a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f26187a.m15602a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
