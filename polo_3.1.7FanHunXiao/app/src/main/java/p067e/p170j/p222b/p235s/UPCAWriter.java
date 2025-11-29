package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import java.util.Map;
import p067e.p170j.p222b.Writer;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.s.t */
/* loaded from: classes.dex */
public final class UPCAWriter implements Writer {

    /* renamed from: a */
    public final EAN13Writer f16881a = new EAN13Writer();

    @Override // p067e.p170j.p222b.Writer
    /* renamed from: a */
    public BitMatrix mo5271a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.UPC_A) {
            return this.f16881a.mo5271a("0".concat(String.valueOf(str)), BarcodeFormat.EAN_13, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(barcodeFormat)));
    }
}
