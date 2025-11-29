package com.google.zxing.p223a;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.p223a.p226c.AztecCode;
import com.google.zxing.p223a.p226c.C4259c;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* renamed from: com.google.zxing.a.c */
/* loaded from: classes.dex */
public final class AztecWriter implements Writer {
    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12405a(String str, BarcodeFormat barcodeFormat, int i, int i2) {
        return mo12404a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo12404a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
        int i3;
        int i4;
        Charset charset;
        Charset charset2 = StandardCharsets.ISO_8859_1;
        int i5 = 33;
        if (map != null) {
            if (map.containsKey(EncodeHintType.CHARACTER_SET)) {
                charset2 = Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString());
            }
            if (map.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                i5 = Integer.parseInt(map.get(EncodeHintType.ERROR_CORRECTION).toString());
            }
            if (map.containsKey(EncodeHintType.AZTEC_LAYERS)) {
                i3 = Integer.parseInt(map.get(EncodeHintType.AZTEC_LAYERS).toString());
                charset = charset2;
                i4 = i5;
            } else {
                charset = charset2;
                i4 = i5;
                i3 = 0;
            }
        } else {
            charset = charset2;
            i4 = 33;
            i3 = 0;
        }
        return m13380a(str, barcodeFormat, i, i2, charset, i4, i3);
    }

    /* renamed from: a */
    private static BitMatrix m13380a(String str, BarcodeFormat barcodeFormat, int i, int i2, Charset charset, int i3, int i4) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return m13381a(C4259c.m13361a(str.getBytes(charset), i3, i4), i, i2);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(barcodeFormat)));
    }

    /* renamed from: a */
    private static BitMatrix m13381a(AztecCode aVar, int i, int i2) {
        BitMatrix e = aVar.m13370e();
        if (e != null) {
            int f = e.m13087f();
            int g = e.m13086g();
            int max = Math.max(i, f);
            int max2 = Math.max(i2, g);
            int min = Math.min(max / f, max2 / g);
            int i3 = (max - (f * min)) / 2;
            int i4 = (max2 - (g * min)) / 2;
            BitMatrix bVar = new BitMatrix(max, max2);
            int i5 = 0;
            while (i5 < g) {
                int i6 = i3;
                int i7 = 0;
                while (i7 < f) {
                    if (e.m13104a(i7, i5)) {
                        bVar.m13103a(i6, i4, min, min);
                    }
                    i7++;
                    i6 += min;
                }
                i5++;
                i4 += min;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }
}
