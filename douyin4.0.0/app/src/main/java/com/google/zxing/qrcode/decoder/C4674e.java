package com.google.zxing.qrcode.decoder;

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
/* renamed from: com.google.zxing.qrcode.decoder.e */
/* loaded from: classes2.dex */
public final class C4674e {

    /* renamed from: a */
    private final ReedSolomonDecoder f26522a = new ReedSolomonDecoder(GenericGF.f25945e);

    /* renamed from: a */
    public DecoderResult m14892a(boolean[][] zArr) throws ChecksumException, FormatException {
        return m14891a(zArr, (Map<DecodeHintType, ?>) null);
    }

    /* renamed from: a */
    public DecoderResult m14891a(boolean[][] zArr, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        return m14895a(BitMatrix.m15683a(zArr), map);
    }

    /* renamed from: a */
    public DecoderResult m14896a(BitMatrix bVar) throws ChecksumException, FormatException {
        return m14895a(bVar, (Map<DecodeHintType, ?>) null);
    }

    /* renamed from: a */
    public DecoderResult m14895a(BitMatrix bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        ChecksumException e;
        C4662a aVar = new C4662a(bVar);
        FormatException e2 = null;
        try {
            return m14894a(aVar, map);
        } catch (ChecksumException e3) {
            e = e3;
            try {
                aVar.m14911d();
                aVar.m14914a(true);
                aVar.m14913b();
                aVar.m14916a();
                aVar.m14910e();
                DecoderResult a = m14894a(aVar, map);
                a.m15661a(new QRCodeDecoderMetaData(true));
                return a;
            } catch (ChecksumException | FormatException unused) {
                if (e2 != null) {
                    throw e2;
                }
                throw e;
            }
        } catch (FormatException e4) {
            e2 = e4;
            e = null;
            aVar.m14911d();
            aVar.m14914a(true);
            aVar.m14913b();
            aVar.m14916a();
            aVar.m14910e();
            DecoderResult a2 = m14894a(aVar, map);
            a2.m15661a(new QRCodeDecoderMetaData(true));
            return a2;
        }
    }

    /* renamed from: a */
    private DecoderResult m14894a(C4662a aVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        C4675h b = aVar.m14913b();
        ErrorCorrectionLevel a = aVar.m14916a().m14890a();
        C4663b[] a2 = C4663b.m14908a(aVar.m14912c(), b, a);
        int i = 0;
        for (C4663b bVar : a2) {
            i += bVar.m14909a();
        }
        byte[] bArr = new byte[i];
        int length = a2.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            C4663b bVar2 = a2[i2];
            byte[] b2 = bVar2.m14907b();
            int a3 = bVar2.m14909a();
            m14893a(b2, a3);
            for (int i4 = 0; i4 < a3; i4++) {
                i3++;
                bArr[i3] = b2[i4];
            }
            i2++;
            i3 = i3;
        }
        return C4672d.m14899a(bArr, b, a, map);
    }

    /* renamed from: a */
    private void m14893a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f26522a.m15602a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
