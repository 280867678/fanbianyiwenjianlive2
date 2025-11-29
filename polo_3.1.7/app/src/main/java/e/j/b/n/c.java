package e.j.b.n;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import e.j.b.m;
import e.j.b.n.e.a;
import e.j.b.o.b;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* compiled from: AztecWriter.java */
/* loaded from: classes.dex */
public final class c implements m {
    @Override // e.j.b.m
    public b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) {
        int i4;
        int i5;
        Charset charset;
        Charset charset2 = StandardCharsets.ISO_8859_1;
        int i6 = 33;
        if (map != null) {
            if (map.containsKey(EncodeHintType.CHARACTER_SET)) {
                charset2 = Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString());
            }
            if (map.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                i6 = Integer.parseInt(map.get(EncodeHintType.ERROR_CORRECTION).toString());
            }
            if (map.containsKey(EncodeHintType.AZTEC_LAYERS)) {
                i4 = Integer.parseInt(map.get(EncodeHintType.AZTEC_LAYERS).toString());
                charset = charset2;
                i5 = i6;
                return a(str, barcodeFormat, i2, i3, charset, i5, i4);
            }
            charset = charset2;
            i5 = i6;
        } else {
            charset = charset2;
            i5 = 33;
        }
        i4 = 0;
        return a(str, barcodeFormat, i2, i3, charset, i5, i4);
    }

    public static b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Charset charset, int i4, int i5) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return a(e.j.b.n.e.c.a(str.getBytes(charset), i4, i5), i2, i3);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(barcodeFormat)));
    }

    public static b a(a aVar, int i2, int i3) {
        b a2 = aVar.a();
        if (a2 != null) {
            int f2 = a2.f();
            int d2 = a2.d();
            int max = Math.max(i2, f2);
            int max2 = Math.max(i3, d2);
            int min = Math.min(max / f2, max2 / d2);
            int i4 = (max - (f2 * min)) / 2;
            int i5 = (max2 - (d2 * min)) / 2;
            b bVar = new b(max, max2);
            int i6 = 0;
            while (i6 < d2) {
                int i7 = i4;
                int i8 = 0;
                while (i8 < f2) {
                    if (a2.b(i8, i6)) {
                        bVar.a(i7, i5, min, min);
                    }
                    i8++;
                    i7 += min;
                }
                i6++;
                i5 += min;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }
}
