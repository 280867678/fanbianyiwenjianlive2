package cn.bingoogolapple.qrcode.zxing;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.BarcodeType;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import java.util.Map;
import p062d.p063a.p064a.p065a.ScanResult;
import p062d.p063a.p064a.p066b.QRCodeDecoder;
import p067e.p170j.p222b.MultiFormatReader;

/* loaded from: classes.dex */
public class ZXingView extends QRCodeView {

    /* renamed from: r */
    public MultiFormatReader f215r;

    /* renamed from: s */
    public Map<DecodeHintType, Object> f216s;

    public ZXingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: a */
    public ScanResult mo21456a(Bitmap bitmap) {
        return new ScanResult(QRCodeDecoder.m11026a(bitmap));
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: d */
    public void mo21453d() {
        this.f215r = new MultiFormatReader();
        BarcodeType barcodeType = this.f145k;
        if (barcodeType == BarcodeType.ONE_DIMENSION) {
            this.f215r.m5921a(QRCodeDecoder.f11716b);
        } else if (barcodeType == BarcodeType.TWO_DIMENSION) {
            this.f215r.m5921a(QRCodeDecoder.f11717c);
        } else if (barcodeType == BarcodeType.ONLY_QR_CODE) {
            this.f215r.m5921a(QRCodeDecoder.f11718d);
        } else if (barcodeType == BarcodeType.ONLY_CODE_128) {
            this.f215r.m5921a(QRCodeDecoder.f11719e);
        } else if (barcodeType == BarcodeType.ONLY_EAN_13) {
            this.f215r.m5921a(QRCodeDecoder.f11720f);
        } else if (barcodeType == BarcodeType.HIGH_FREQUENCY) {
            this.f215r.m5921a(QRCodeDecoder.f11721g);
        } else if (barcodeType == BarcodeType.CUSTOM) {
            this.f215r.m5921a(this.f216s);
        } else {
            this.f215r.m5921a(QRCodeDecoder.f11715a);
        }
    }

    public void setType(BarcodeType barcodeType, Map<DecodeHintType, Object> map) {
        Map<DecodeHintType, Object> map2;
        this.f145k = barcodeType;
        this.f216s = map;
        if (this.f145k != BarcodeType.CUSTOM || ((map2 = this.f216s) != null && !map2.isEmpty())) {
            mo21453d();
            return;
        }
        throw new RuntimeException("barcodeType 为 BarcodeType.CUSTOM 时 hintMap 不能为空");
    }

    public ZXingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p062d.p063a.p064a.p065a.ScanResult mo21454a(byte[] r15, int r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bingoogolapple.qrcode.zxing.ZXingView.mo21454a(byte[], int, int, boolean):d.a.a.a.d");
    }

    /* renamed from: a */
    public final boolean m21455a(BarcodeFormat barcodeFormat) {
        return m21488a() && barcodeFormat == BarcodeFormat.QR_CODE;
    }
}
