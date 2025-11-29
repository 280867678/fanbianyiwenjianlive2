package com.google.zxing.datamatrix.p237a;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* compiled from: Decoder.java */
/* renamed from: com.google.zxing.datamatrix.a.d */
/* loaded from: classes.dex */
public final class C4275d {

    /* renamed from: a */
    private final ReedSolomonDecoder f24161a = new ReedSolomonDecoder(GenericGF.f23920f);

    /* renamed from: a */
    public DecoderResult m12805a(boolean[][] zArr) throws FormatException, ChecksumException {
        return m12807a(BitMatrix.m13098a(zArr));
    }

    /* renamed from: a */
    public DecoderResult m12807a(BitMatrix bVar) throws FormatException, ChecksumException {
        C4271a aVar = new C4271a(bVar);
        DataBlock[] a = DataBlock.m12818a(aVar.m12825b(), aVar.m12829a());
        int i = 0;
        for (DataBlock bVar2 : a) {
            i += bVar2.m12819a();
        }
        byte[] bArr = new byte[i];
        int length = a.length;
        for (int i2 = 0; i2 < length; i2++) {
            DataBlock bVar3 = a[i2];
            byte[] b = bVar3.m12817b();
            int a2 = bVar3.m12819a();
            m12806a(b, a2);
            for (int i3 = 0; i3 < a2; i3++) {
                bArr[(i3 * length) + i2] = b[i3];
            }
        }
        return C4272c.m12811a(bArr);
    }

    /* renamed from: a */
    private void m12806a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f24161a.m13017a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
