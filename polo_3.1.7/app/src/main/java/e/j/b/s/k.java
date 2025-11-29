package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import e.j.b.o.b;
import java.util.Map;

/* compiled from: EAN8Writer.java */
/* loaded from: classes.dex */
public final class k extends y {
    @Override // e.j.b.s.r, e.j.b.m
    public b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_8) {
            return super.a(str, barcodeFormat, i2, i3, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // e.j.b.s.r
    public boolean[] a(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + x.b(str);
            } catch (FormatException e2) {
                throw new IllegalArgumentException(e2);
            }
        } else if (length == 8) {
            try {
                if (!x.a((CharSequence) str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[67];
        int a2 = r.a(zArr, 0, x.f11248d, true) + 0;
        for (int i2 = 0; i2 <= 3; i2++) {
            a2 += r.a(zArr, a2, x.f11251g[Character.digit(str.charAt(i2), 10)], false);
        }
        int a3 = a2 + r.a(zArr, a2, x.f11249e, false);
        for (int i3 = 4; i3 <= 7; i3++) {
            a3 += r.a(zArr, a3, x.f11251g[Character.digit(str.charAt(i3), 10)], true);
        }
        r.a(zArr, a3, x.f11248d, true);
        return zArr;
    }
}
