package com.google.zxing.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import com.google.zxing.common.b;
import java.util.Map;

/* compiled from: EAN8Writer.java */
/* loaded from: classes2.dex */
public final class l extends z {

    /* renamed from: a  reason: collision with root package name */
    private static final int f7620a = 67;

    @Override // com.google.zxing.s.s, com.google.zxing.n
    public b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_8) {
            return super.a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.s.s
    public boolean[] a(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + y.b(str);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        } else if (length == 8) {
            try {
                if (!y.a((CharSequence) str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[67];
        int a2 = s.a(zArr, 0, y.f, true) + 0;
        for (int i = 0; i <= 3; i++) {
            a2 += s.a(zArr, a2, y.i[Character.digit(str.charAt(i), 10)], false);
        }
        int a3 = a2 + s.a(zArr, a2, y.g, false);
        for (int i2 = 4; i2 <= 7; i2++) {
            a3 += s.a(zArr, a3, y.i[Character.digit(str.charAt(i2), 10)], true);
        }
        s.a(zArr, a3, y.f, true);
        return zArr;
    }
}
