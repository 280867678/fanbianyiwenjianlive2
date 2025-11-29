package cn.bingoogolapple.qrcode.zxing;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.BarcodeType;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import cn.bingoogolapple.qrcode.core.e;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.f;
import java.util.Map;

/* loaded from: classes.dex */
public class ZXingView extends QRCodeView {
    private f H0;
    private Map<DecodeHintType, Object> I0;

    public ZXingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(BarcodeType barcodeType, Map<DecodeHintType, Object> map) {
        Map<DecodeHintType, Object> map2;
        this.x0 = barcodeType;
        this.I0 = map;
        if (this.x0 != BarcodeType.CUSTOM || ((map2 = this.I0) != null && !map2.isEmpty())) {
            i();
            return;
        }
        throw new RuntimeException("barcodeType 为 BarcodeType.CUSTOM 时 hintMap 不能为空");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    public e b(Bitmap bitmap) {
        return new e(b.a(bitmap));
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    protected void i() {
        this.H0 = new f();
        BarcodeType barcodeType = this.x0;
        if (barcodeType == BarcodeType.ONE_DIMENSION) {
            this.H0.a(b.f2919b);
        } else if (barcodeType == BarcodeType.TWO_DIMENSION) {
            this.H0.a(b.f2920c);
        } else if (barcodeType == BarcodeType.ONLY_QR_CODE) {
            this.H0.a(b.f2921d);
        } else if (barcodeType == BarcodeType.ONLY_CODE_128) {
            this.H0.a(b.e);
        } else if (barcodeType == BarcodeType.ONLY_EAN_13) {
            this.H0.a(b.f);
        } else if (barcodeType == BarcodeType.HIGH_FREQUENCY) {
            this.H0.a(b.g);
        } else if (barcodeType == BarcodeType.CUSTOM) {
            this.H0.a(this.I0);
        } else {
            this.H0.a(b.f2918a);
        }
    }

    public ZXingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public cn.bingoogolapple.qrcode.core.e a(byte[] r15, int r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bingoogolapple.qrcode.zxing.ZXingView.a(byte[], int, int, boolean):cn.bingoogolapple.qrcode.core.e");
    }

    private boolean a(BarcodeFormat barcodeFormat) {
        return e() && barcodeFormat == BarcodeFormat.QR_CODE;
    }
}
