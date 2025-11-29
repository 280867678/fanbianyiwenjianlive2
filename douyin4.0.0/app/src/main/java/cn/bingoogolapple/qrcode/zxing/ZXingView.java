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
    private MultiFormatReader f10605i;

    /* renamed from: j */
    private Map<DecodeHintType, Object> f10606j;

    public ZXingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZXingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: a */
    protected void mo33492a() {
        this.f10605i = new MultiFormatReader();
        if (this.f10513h == BarcodeType.ONE_DIMENSION) {
            this.f10605i.m15274a(QRCodeDecoder.f10614b);
        } else if (this.f10513h == BarcodeType.TWO_DIMENSION) {
            this.f10605i.m15274a(QRCodeDecoder.f10615c);
        } else if (this.f10513h == BarcodeType.ONLY_QR_CODE) {
            this.f10605i.m15274a(QRCodeDecoder.f10616d);
        } else if (this.f10513h == BarcodeType.ONLY_CODE_128) {
            this.f10605i.m15274a(QRCodeDecoder.f10617e);
        } else if (this.f10513h == BarcodeType.ONLY_EAN_13) {
            this.f10605i.m15274a(QRCodeDecoder.f10618f);
        } else if (this.f10513h == BarcodeType.HIGH_FREQUENCY) {
            this.f10605i.m15274a(QRCodeDecoder.f10619g);
        } else if (this.f10513h == BarcodeType.CUSTOM) {
            this.f10605i.m15274a(this.f10606j);
        } else {
            this.f10605i.m15274a(QRCodeDecoder.f10613a);
        }
    }

    /* renamed from: a */
    public void m33491a(BarcodeType barcodeType, Map<DecodeHintType, Object> map) {
        Map<DecodeHintType, Object> map2;
        this.f10513h = barcodeType;
        this.f10606j = map;
        if (this.f10513h != BarcodeType.CUSTOM || ((map2 = this.f10606j) != null && !map2.isEmpty())) {
            mo33492a();
            return;
        }
        throw new RuntimeException("barcodeType 为 BarcodeType.CUSTOM 时 hintMap 不能为空");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: b */
    public ScanResult mo7464b(Bitmap bitmap) {
        return new ScanResult(QRCodeDecoder.m33489a(bitmap));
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
    public cn.bingoogolapple.qrcode.core.ScanResult mo7465a(byte[] r15, int r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bingoogolapple.qrcode.zxing.ZXingView.mo7465a(byte[], int, int, boolean):cn.bingoogolapple.qrcode.core.e");
    }

    /* renamed from: a */
    private boolean m33490a(BarcodeFormat barcodeFormat) {
        return m33550p() && barcodeFormat == BarcodeFormat.QR_CODE;
    }
}
