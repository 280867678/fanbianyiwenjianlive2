package com.google.zxing.aztec;

import com.google.zxing.AbstractC7116n;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.aztec.p222b.C7009a;
import com.google.zxing.aztec.p222b.C7011c;
import com.google.zxing.common.C7061b;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* renamed from: com.google.zxing.aztec.c */
/* loaded from: classes4.dex */
public final class C7017c implements AbstractC7116n {
    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46071a(String str, BarcodeFormat barcodeFormat, int i, int i2) {
        return mo46070a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46070a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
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
                return m47015a(str, barcodeFormat, i, i2, charset, i4, i3);
            }
            charset = charset2;
            i4 = i5;
        } else {
            charset = charset2;
            i4 = 33;
        }
        i3 = 0;
        return m47015a(str, barcodeFormat, i, i2, charset, i4, i3);
    }

    /* renamed from: a */
    private static C7061b m47015a(String str, BarcodeFormat barcodeFormat, int i, int i2, Charset charset, int i3, int i4) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return m47016a(C7011c.m47040a(str.getBytes(charset), i3, i4), i, i2);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(barcodeFormat)));
    }

    /* renamed from: a */
    private static C7061b m47016a(C7009a aVar, int i, int i2) {
        C7061b e = aVar.m47049e();
        if (e != null) {
            int f = e.m46776f();
            int g = e.m46775g();
            int max = Math.max(i, f);
            int max2 = Math.max(i2, g);
            int min = Math.min(max / f, max2 / g);
            int i3 = (max - (f * min)) / 2;
            int i4 = (max2 - (g * min)) / 2;
            C7061b bVar = new C7061b(max, max2);
            int i5 = 0;
            while (i5 < g) {
                int i6 = i3;
                int i7 = 0;
                while (i7 < f) {
                    if (e.m46793a(i7, i5)) {
                        bVar.m46792a(i6, i4, min, min);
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
