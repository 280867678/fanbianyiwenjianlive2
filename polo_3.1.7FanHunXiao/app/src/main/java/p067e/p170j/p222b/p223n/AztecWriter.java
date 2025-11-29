package p067e.p170j.p222b.p223n;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import p067e.p170j.p222b.Writer;
import p067e.p170j.p222b.p223n.p225e.AztecCode;
import p067e.p170j.p222b.p223n.p225e.Encoder;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.n.c */
/* loaded from: classes.dex */
public final class AztecWriter implements Writer {
    @Override // p067e.p170j.p222b.Writer
    /* renamed from: a */
    public BitMatrix mo5271a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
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
                return m5898a(str, barcodeFormat, i, i2, charset, i4, i3);
            }
            charset = charset2;
            i4 = i5;
        } else {
            charset = charset2;
            i4 = 33;
        }
        i3 = 0;
        return m5898a(str, barcodeFormat, i, i2, charset, i4, i3);
    }

    /* renamed from: a */
    public static BitMatrix m5898a(String str, BarcodeFormat barcodeFormat, int i, int i2, Charset charset, int i3, int i4) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return m5899a(Encoder.m5863a(str.getBytes(charset), i3, i4), i, i2);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(barcodeFormat)));
    }

    /* renamed from: a */
    public static BitMatrix m5899a(AztecCode aVar, int i, int i2) {
        BitMatrix a = aVar.m5876a();
        if (a != null) {
            int f = a.m5810f();
            int d = a.m5812d();
            int max = Math.max(i, f);
            int max2 = Math.max(i2, d);
            int min = Math.min(max / f, max2 / d);
            int i3 = (max - (f * min)) / 2;
            int i4 = (max2 - (d * min)) / 2;
            BitMatrix bVar = new BitMatrix(max, max2);
            int i5 = 0;
            while (i5 < d) {
                int i6 = i3;
                int i7 = 0;
                while (i7 < f) {
                    if (a.m5816b(i7, i5)) {
                        bVar.m5821a(i6, i4, min, min);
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
