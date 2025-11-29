package cn.bingoogolapple.qrcode.zxing;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.BarcodeType;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import cn.bingoogolapple.qrcode.core.ScanResult;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import java.util.Map;

/* loaded from: classes.dex */
public class ZXingView extends QRCodeView {

    /* renamed from: i */
    private MultiFormatReader f9081i;

    /* renamed from: j */
    private Map<DecodeHintType, Object> f9082j;

    public ZXingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZXingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: a */
    protected void mo29635a() {
        this.f9081i = new MultiFormatReader();
        if (this.f8989h == BarcodeType.ONE_DIMENSION) {
            this.f9081i.m12689a(QRCodeDecoder.f9090b);
        } else if (this.f8989h == BarcodeType.TWO_DIMENSION) {
            this.f9081i.m12689a(QRCodeDecoder.f9091c);
        } else if (this.f8989h == BarcodeType.ONLY_QR_CODE) {
            this.f9081i.m12689a(QRCodeDecoder.f9092d);
        } else if (this.f8989h == BarcodeType.ONLY_CODE_128) {
            this.f9081i.m12689a(QRCodeDecoder.f9093e);
        } else if (this.f8989h == BarcodeType.ONLY_EAN_13) {
            this.f9081i.m12689a(QRCodeDecoder.f9094f);
        } else if (this.f8989h == BarcodeType.HIGH_FREQUENCY) {
            this.f9081i.m12689a(QRCodeDecoder.f9095g);
        } else if (this.f8989h == BarcodeType.CUSTOM) {
            this.f9081i.m12689a(this.f9082j);
        } else {
            this.f9081i.m12689a(QRCodeDecoder.f9089a);
        }
    }

    /* renamed from: a */
    public void m29634a(BarcodeType barcodeType, Map<DecodeHintType, Object> map) {
        Map<DecodeHintType, Object> map2;
        this.f8989h = barcodeType;
        this.f9082j = map;
        if (this.f8989h != BarcodeType.CUSTOM || ((map2 = this.f9082j) != null && !map2.isEmpty())) {
            mo29635a();
            return;
        }
        throw new RuntimeException("barcodeType 为 BarcodeType.CUSTOM 时 hintMap 不能为空");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: b */
    public ScanResult mo7125b(Bitmap bitmap) {
        return new ScanResult(QRCodeDecoder.m29632a(bitmap));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public cn.bingoogolapple.qrcode.core.ScanResult mo7126a(byte[] r15, int r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bingoogolapple.qrcode.zxing.ZXingView.mo7126a(byte[], int, int, boolean):cn.bingoogolapple.qrcode.core.e");
    }

    /* renamed from: a */
    private boolean m29633a(BarcodeFormat barcodeFormat) {
        return m29693p() && barcodeFormat == BarcodeFormat.QR_CODE;
    }
}
