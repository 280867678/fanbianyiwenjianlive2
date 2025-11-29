package cn.bingoogolapple.qrcode.zxing;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.BarcodeType;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import d.a.a.a.d;
import d.a.a.b.a;
import e.j.b.e;
import java.util.Map;

/* loaded from: classes.dex */
public class ZXingView extends QRCodeView {
    public e r;
    public Map<DecodeHintType, Object> s;

    public ZXingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    public d a(Bitmap bitmap) {
        return new d(a.a(bitmap));
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    public void d() {
        this.r = new e();
        BarcodeType barcodeType = this.k;
        if (barcodeType == BarcodeType.ONE_DIMENSION) {
            this.r.a(a.f7507b);
        } else if (barcodeType == BarcodeType.TWO_DIMENSION) {
            this.r.a(a.f7508c);
        } else if (barcodeType == BarcodeType.ONLY_QR_CODE) {
            this.r.a(a.f7509d);
        } else if (barcodeType == BarcodeType.ONLY_CODE_128) {
            this.r.a(a.f7510e);
        } else if (barcodeType == BarcodeType.ONLY_EAN_13) {
            this.r.a(a.f7511f);
        } else if (barcodeType == BarcodeType.HIGH_FREQUENCY) {
            this.r.a(a.f7512g);
        } else if (barcodeType == BarcodeType.CUSTOM) {
            this.r.a(this.s);
        } else {
            this.r.a(a.f7506a);
        }
    }

    public void setType(BarcodeType barcodeType, Map<DecodeHintType, Object> map) {
        Map<DecodeHintType, Object> map2;
        this.k = barcodeType;
        this.s = map;
        if (this.k != BarcodeType.CUSTOM || ((map2 = this.s) != null && !map2.isEmpty())) {
            d();
            return;
        }
        throw new RuntimeException("barcodeType 为 BarcodeType.CUSTOM 时 hintMap 不能为空");
    }

    public ZXingView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d.a.a.a.d a(byte[] r15, int r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bingoogolapple.qrcode.zxing.ZXingView.a(byte[], int, int, boolean):d.a.a.a.d");
    }

    public final boolean a(BarcodeFormat barcodeFormat) {
        return a() && barcodeFormat == BarcodeFormat.QR_CODE;
    }
}
