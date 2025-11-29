package e.j.b.s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import e.j.b.o.b;
import java.util.Map;

/* compiled from: EAN13Writer.java */
/* loaded from: classes.dex */
public final class i extends y {
    @Override // e.j.b.s.r, e.j.b.m
    public b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.a(str, barcodeFormat, i2, i3, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // e.j.b.s.r
    public boolean[] a(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + x.b(str);
            } catch (FormatException e2) {
                throw new IllegalArgumentException(e2);
            }
        } else if (length == 13) {
            try {
                if (!x.a((CharSequence) str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
        }
        int i2 = h.j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int a2 = r.a(zArr, 0, x.f11248d, true) + 0;
        for (int i3 = 1; i3 <= 6; i3++) {
            int digit = Character.digit(str.charAt(i3), 10);
            if (((i2 >> (6 - i3)) & 1) == 1) {
                digit += 10;
            }
            a2 += r.a(zArr, a2, x.f11252h[digit], false);
        }
        int a3 = a2 + r.a(zArr, a2, x.f11249e, false);
        for (int i4 = 7; i4 <= 12; i4++) {
            a3 += r.a(zArr, a3, x.f11251g[Character.digit(str.charAt(i4), 10)], true);
        }
        r.a(zArr, a3, x.f11248d, true);
        return zArr;
    }
}
