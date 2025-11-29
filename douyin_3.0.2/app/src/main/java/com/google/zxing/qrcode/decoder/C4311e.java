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
/* loaded from: classes.dex */
public final class C4311e {

    /* renamed from: a */
    private final ReedSolomonDecoder f24496a = new ReedSolomonDecoder(GenericGF.f23919e);

    /* renamed from: a */
    public DecoderResult m12307a(boolean[][] zArr) throws ChecksumException, FormatException {
        return m12306a(zArr, (Map<DecodeHintType, ?>) null);
    }

    /* renamed from: a */
    public DecoderResult m12306a(boolean[][] zArr, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        return m12310a(BitMatrix.m13098a(zArr), map);
    }

    /* renamed from: a */
    public DecoderResult m12311a(BitMatrix bVar) throws ChecksumException, FormatException {
        return m12310a(bVar, (Map<DecodeHintType, ?>) null);
    }

    /* renamed from: a */
    public DecoderResult m12310a(BitMatrix bVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        ChecksumException e;
        C4299a aVar = new C4299a(bVar);
        FormatException e2 = null;
        try {
            return m12309a(aVar, map);
        } catch (ChecksumException e3) {
            e = e3;
            try {
                aVar.m12326d();
                aVar.m12329a(true);
                aVar.m12328b();
                aVar.m12331a();
                aVar.m12325e();
                DecoderResult a = m12309a(aVar, map);
                a.m13076a(new QRCodeDecoderMetaData(true));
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
            aVar.m12326d();
            aVar.m12329a(true);
            aVar.m12328b();
            aVar.m12331a();
            aVar.m12325e();
            DecoderResult a2 = m12309a(aVar, map);
            a2.m13076a(new QRCodeDecoderMetaData(true));
            return a2;
        }
    }

    /* renamed from: a */
    private DecoderResult m12309a(C4299a aVar, Map<DecodeHintType, ?> map) throws FormatException, ChecksumException {
        C4312h b = aVar.m12328b();
        ErrorCorrectionLevel a = aVar.m12331a().m12305a();
        C4300b[] a2 = C4300b.m12323a(aVar.m12327c(), b, a);
        int i = 0;
        for (C4300b bVar : a2) {
            i += bVar.m12324a();
        }
        byte[] bArr = new byte[i];
        int length = a2.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            C4300b bVar2 = a2[i2];
            byte[] b2 = bVar2.m12322b();
            int a3 = bVar2.m12324a();
            m12308a(b2, a3);
            for (int i4 = 0; i4 < a3; i4++) {
                i3++;
                bArr[i3] = b2[i4];
            }
            i2++;
            i3 = i3;
        }
        return C4309d.m12314a(bArr, b, a, map);
    }

    /* renamed from: a */
    private void m12308a(byte[] bArr, int i) throws ChecksumException {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        try {
            this.f24496a.m13017a(iArr, bArr.length - i);
            for (int i3 = 0; i3 < i; i3++) {
                bArr[i3] = (byte) iArr[i3];
            }
        } catch (ReedSolomonException unused) {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
