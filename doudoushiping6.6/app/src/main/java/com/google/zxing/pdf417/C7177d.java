package com.google.zxing.pdf417;

import com.google.zxing.AbstractC7116n;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import com.google.zxing.pdf417.encoder.C7193c;
import com.google.zxing.pdf417.encoder.C7194d;
import com.google.zxing.pdf417.encoder.Compaction;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;

/* renamed from: com.google.zxing.pdf417.d */
/* loaded from: classes4.dex */
public final class C7177d implements AbstractC7116n {

    /* renamed from: a */
    private static final int f23643a = 30;

    /* renamed from: b */
    private static final int f23644b = 2;

    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46070a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        int i3;
        int i4;
        if (barcodeFormat == BarcodeFormat.PDF_417) {
            C7194d dVar = new C7194d();
            int i5 = 30;
            int i6 = 2;
            if (map != null) {
                if (map.containsKey(EncodeHintType.PDF417_COMPACT)) {
                    dVar.m46169a(Boolean.valueOf(map.get(EncodeHintType.PDF417_COMPACT).toString()).booleanValue());
                }
                if (map.containsKey(EncodeHintType.PDF417_COMPACTION)) {
                    dVar.m46173a(Compaction.valueOf(map.get(EncodeHintType.PDF417_COMPACTION).toString()));
                }
                if (map.containsKey(EncodeHintType.PDF417_DIMENSIONS)) {
                    C7193c cVar = (C7193c) map.get(EncodeHintType.PDF417_DIMENSIONS);
                    dVar.m46175a(cVar.m46181b(), cVar.m46182a(), cVar.m46179d(), cVar.m46180c());
                }
                if (map.containsKey(EncodeHintType.MARGIN)) {
                    i5 = Integer.parseInt(map.get(EncodeHintType.MARGIN).toString());
                }
                if (map.containsKey(EncodeHintType.ERROR_CORRECTION)) {
                    i6 = Integer.parseInt(map.get(EncodeHintType.ERROR_CORRECTION).toString());
                }
                if (map.containsKey(EncodeHintType.CHARACTER_SET)) {
                    dVar.m46170a(Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString()));
                }
                i3 = i5;
                i4 = i6;
            } else {
                i4 = 2;
                i3 = 30;
            }
            return m46313a(dVar, str, i4, i, i2, i3);
        }
        throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46071a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo46070a(str, barcodeFormat, i, i2, null);
    }

    /* renamed from: a */
    private static C7061b m46313a(C7194d dVar, String str, int i, int i2, int i3, int i4) throws WriterException {
        boolean z;
        dVar.m46171a(str, i);
        byte[][] a = dVar.m46178a().m46190a(1, 4);
        if ((i3 > i2) != (a[0].length < a.length)) {
            a = m46312a(a);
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
            return m46311a(a, i4);
        }
        byte[][] a2 = dVar.m46178a().m46190a(length, length << 2);
        if (z) {
            a2 = m46312a(a2);
        }
        return m46311a(a2, i4);
    }

    /* renamed from: a */
    private static C7061b m46311a(byte[][] bArr, int i) {
        int i2 = i * 2;
        C7061b bVar = new C7061b(bArr[0].length + i2, bArr.length + i2);
        bVar.m46794a();
        int g = (bVar.m46775g() - i) - 1;
        int i3 = 0;
        while (i3 < bArr.length) {
            byte[] bArr2 = bArr[i3];
            for (int i4 = 0; i4 < bArr[0].length; i4++) {
                if (bArr2[i4] == 1) {
                    bVar.m46785b(i4 + i, g);
                }
            }
            i3++;
            g--;
        }
        return bVar;
    }

    /* renamed from: a */
    private static byte[][] m46312a(byte[][] bArr) {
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
