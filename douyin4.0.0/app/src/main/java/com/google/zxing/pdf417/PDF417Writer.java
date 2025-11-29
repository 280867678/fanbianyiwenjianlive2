package com.google.zxing.pdf417;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.pdf417.encoder.Compaction;
import com.google.zxing.pdf417.encoder.Dimensions;
import com.google.zxing.pdf417.encoder.PDF417;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;

/* renamed from: com.google.zxing.pdf417.d */
/* loaded from: classes2.dex */
public final class PDF417Writer implements Writer {

    /* renamed from: a */
    private static final int f26395a = 30;

    /* renamed from: b */
    private static final int f26396b = 2;

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14989a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.PDF_417) {
            PDF417 dVar = new PDF417();
            int i3 = 30;
            int i4 = 2;
            if (map != null) {
                if (map.containsKey(EncodeHintType.PDF417_COMPACT)) {
                    dVar.m15062a(Boolean.valueOf(map.get(EncodeHintType.PDF417_COMPACT).toString()).booleanValue());
                }
                if (map.containsKey(EncodeHintType.PDF417_COMPACTION)) {
                    dVar.m15066a(Compaction.valueOf(map.get(EncodeHintType.PDF417_COMPACTION).toString()));
                }
                if (map.containsKey(EncodeHintType.PDF417_DIMENSIONS)) {
                    Dimensions cVar = (Dimensions) map.get(EncodeHintType.PDF417_DIMENSIONS);
                    dVar.m15068a(cVar.m15074b(), cVar.m15075a(), cVar.m15072d(), cVar.m15073c());
                }
                if (map.containsKey(EncodeHintType.MARGIN)) {
                    i3 = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
                }
                if (map.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                    i4 = Integer.parseInt(map.get(EncodeHintType.ERROR_CORRECTION).toString());
                }
                if (map.containsKey(EncodeHintType.CHARACTER_SET)) {
                    dVar.m15063a(Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString()));
                }
            } else {
                i4 = 2;
                i3 = 30;
            }
            return m15087a(dVar, str, i4, i, i2, i3);
        }
        throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14990a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo14989a(str, barcodeFormat, i, i2, null);
    }

    /* renamed from: a */
    private static BitMatrix m15087a(PDF417 dVar, String str, int i, int i2, int i3, int i4) throws WriterException {
        boolean z;
        dVar.m15064a(str, i);
        byte[][] a = dVar.m15071a().m15083a(1, 4);
        if ((i3 > i2) != (a[0].length < a.length)) {
            a = m15086a(a);
            z = true;
        } else {
            z = false;
        }
        int length = i2 / a[0].length;
        int length2 = i3 / a.length;
        if (length >= length2) {
            length = length2;
        }
        if (length <= 1) {
            return m15085a(a, i4);
        }
        byte[][] a2 = dVar.m15071a().m15083a(length, length << 2);
        if (z) {
            a2 = m15086a(a2);
        }
        return m15085a(a2, i4);
    }

    /* renamed from: a */
    private static BitMatrix m15085a(byte[][] bArr, int i) {
        int i2 = i * 2;
        BitMatrix bVar = new BitMatrix(bArr[0].length + i2, bArr.length + i2);
        bVar.m15690a();
        int g = (bVar.m15671g() - i) - 1;
        int i3 = 0;
        while (i3 < bArr.length) {
            byte[] bArr2 = bArr[i3];
            for (int i4 = 0; i4 < bArr[0].length; i4++) {
                if (bArr2[i4] == 1) {
                    bVar.m15681b(i4 + i, g);
                }
            }
            i3++;
            g--;
        }
        return bVar;
    }

    /* renamed from: a */
    private static byte[][] m15086a(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(byte.class, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }
}
