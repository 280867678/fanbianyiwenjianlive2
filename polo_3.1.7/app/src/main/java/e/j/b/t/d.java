package e.j.b.t;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.encoder.Compaction;
import e.j.b.m;
import e.j.b.o.b;
import e.j.b.t.g.c;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;

/* compiled from: PDF417Writer.java */
/* loaded from: classes.dex */
public final class d implements m {
    @Override // e.j.b.m
    public b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.PDF_417) {
            e.j.b.t.g.d dVar = new e.j.b.t.g.d();
            int i4 = 30;
            int i5 = 2;
            if (map != null) {
                if (map.containsKey(EncodeHintType.PDF417_COMPACT)) {
                    dVar.a(Boolean.valueOf(map.get(EncodeHintType.PDF417_COMPACT).toString()).booleanValue());
                }
                if (map.containsKey(EncodeHintType.PDF417_COMPACTION)) {
                    dVar.a(Compaction.valueOf(map.get(EncodeHintType.PDF417_COMPACTION).toString()));
                }
                if (map.containsKey(EncodeHintType.PDF417_DIMENSIONS)) {
                    c cVar = (c) map.get(EncodeHintType.PDF417_DIMENSIONS);
                    dVar.a(cVar.a(), cVar.c(), cVar.b(), cVar.d());
                }
                if (map.containsKey(EncodeHintType.MARGIN)) {
                    i4 = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
                }
                if (map.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                    i5 = Integer.parseInt(map.get(EncodeHintType.ERROR_CORRECTION).toString());
                }
                if (map.containsKey(EncodeHintType.CHARACTER_SET)) {
                    dVar.a(Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString()));
                }
            } else {
                i5 = 2;
                i4 = 30;
            }
            return a(dVar, str, i5, i2, i3, i4);
        }
        throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(barcodeFormat)));
    }

    public static b a(e.j.b.t.g.d dVar, String str, int i2, int i3, int i4, int i5) throws WriterException {
        boolean z;
        dVar.a(str, i2);
        byte[][] a2 = dVar.a().a(1, 4);
        if ((i4 > i3) != (a2[0].length < a2.length)) {
            a2 = a(a2);
            z = true;
        } else {
            z = false;
        }
        int length = i3 / a2[0].length;
        int length2 = i4 / a2.length;
        if (length >= length2) {
            length = length2;
        }
        if (length <= 1) {
            return a(a2, i5);
        }
        byte[][] a3 = dVar.a().a(length, length << 2);
        if (z) {
            a3 = a(a3);
        }
        return a(a3, i5);
    }

    public static b a(byte[][] bArr, int i2) {
        int i3 = i2 * 2;
        b bVar = new b(bArr[0].length + i3, bArr.length + i3);
        bVar.a();
        int d2 = (bVar.d() - i2) - 1;
        int i4 = 0;
        while (i4 < bArr.length) {
            byte[] bArr2 = bArr[i4];
            for (int i5 = 0; i5 < bArr[0].length; i5++) {
                if (bArr2[i5] == 1) {
                    bVar.c(i5 + i2, d2);
                }
            }
            i4++;
            d2--;
        }
        return bVar;
    }

    public static byte[][] a(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance(byte.class, bArr[0].length, bArr.length);
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int length = (bArr.length - i2) - 1;
            for (int i3 = 0; i3 < bArr[0].length; i3++) {
                bArr2[i3][length] = bArr[i2][i3];
            }
        }
        return bArr2;
    }
}
