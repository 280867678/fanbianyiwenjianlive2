package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import java.util.Map;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.s.k */
/* loaded from: classes.dex */
public final class EAN8Writer extends UPCEANWriter {
    @Override // p067e.p170j.p222b.p235s.OneDimensionalCodeWriter, p067e.p170j.p222b.Writer
    /* renamed from: a */
    public BitMatrix mo5271a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.EAN_8) {
            return super.mo5271a(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // p067e.p170j.p222b.p235s.OneDimensionalCodeWriter
    /* renamed from: a */
    public boolean[] mo5481a(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + UPCEANReader.m5460b(str);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        } else if (length == 8) {
            try {
                if (!UPCEANReader.m5461a((CharSequence) str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
        }
        boolean[] zArr = new boolean[67];
        int a = OneDimensionalCodeWriter.m5479a(zArr, 0, UPCEANReader.f16890d, true) + 0;
        for (int i = 0; i <= 3; i++) {
            a += OneDimensionalCodeWriter.m5479a(zArr, a, UPCEANReader.f16893g[Character.digit(str.charAt(i), 10)], false);
        }
        int a2 = a + OneDimensionalCodeWriter.m5479a(zArr, a, UPCEANReader.f16891e, false);
        for (int i2 = 4; i2 <= 7; i2++) {
            a2 += OneDimensionalCodeWriter.m5479a(zArr, a2, UPCEANReader.f16893g[Character.digit(str.charAt(i2), 10)], true);
        }
        OneDimensionalCodeWriter.m5479a(zArr, a2, UPCEANReader.f16890d, true);
        return zArr;
    }
}
