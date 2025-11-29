package p067e.p170j.p222b.p239t;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.encoder.Compaction;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;
import p067e.p170j.p222b.Writer;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p239t.p243g.Dimensions;
import p067e.p170j.p222b.p239t.p243g.PDF417;

/* renamed from: e.j.b.t.d */
/* loaded from: classes.dex */
public final class PDF417Writer implements Writer {
    @Override // p067e.p170j.p222b.Writer
    /* renamed from: a */
    public BitMatrix mo5271a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.PDF_417) {
            PDF417 dVar = new PDF417();
            int i3 = 30;
            int i4 = 2;
            if (map != null) {
                if (map.containsKey(EncodeHintType.PDF417_COMPACT)) {
                    dVar.m5293a(Boolean.valueOf(map.get(EncodeHintType.PDF417_COMPACT).toString()).booleanValue());
                }
                if (map.containsKey(EncodeHintType.PDF417_COMPACTION)) {
                    dVar.m5297a(Compaction.valueOf(map.get(EncodeHintType.PDF417_COMPACTION).toString()));
                }
                if (map.containsKey(EncodeHintType.PDF417_DIMENSIONS)) {
                    Dimensions cVar = (Dimensions) map.get(EncodeHintType.PDF417_DIMENSIONS);
                    dVar.m5299a(cVar.m5306a(), cVar.m5304c(), cVar.m5305b(), cVar.m5303d());
                }
                if (map.containsKey(EncodeHintType.MARGIN)) {
                    i3 = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
                }
                if (map.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                    i4 = Integer.parseInt(map.get(EncodeHintType.ERROR_CORRECTION).toString());
                }
                if (map.containsKey(EncodeHintType.CHARACTER_SET)) {
                    dVar.m5294a(Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString()));
                }
            } else {
                i4 = 2;
                i3 = 30;
            }
            return m5433a(dVar, str, i4, i, i2, i3);
        }
        throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(barcodeFormat)));
    }

    /* renamed from: a */
    public static BitMatrix m5433a(PDF417 dVar, String str, int i, int i2, int i3, int i4) throws WriterException {
        boolean z;
        dVar.m5295a(str, i);
        byte[][] a = dVar.m5302a().m5311a(1, 4);
        if ((i3 > i2) != (a[0].length < a.length)) {
            a = m5432a(a);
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
            return m5431a(a, i4);
        }
        byte[][] a2 = dVar.m5302a().m5311a(length, length << 2);
        if (z) {
            a2 = m5432a(a2);
        }
        return m5431a(a2, i4);
    }

    /* renamed from: a */
    public static BitMatrix m5431a(byte[][] bArr, int i) {
        int i2 = i * 2;
        BitMatrix bVar = new BitMatrix(bArr[0].length + i2, bArr.length + i2);
        bVar.m5823a();
        int d = (bVar.m5812d() - i) - 1;
        int i3 = 0;
        while (i3 < bArr.length) {
            byte[] bArr2 = bArr[i3];
            for (int i4 = 0; i4 < bArr[0].length; i4++) {
                if (bArr2[i4] == 1) {
                    bVar.m5813c(i4 + i, d);
                }
            }
            i3++;
            d--;
        }
        return bVar;
    }

    /* renamed from: a */
    public static byte[][] m5432a(byte[][] bArr) {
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
