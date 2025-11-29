package cn.bingoogolapple.qrcode.zxing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.BarcodeType;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import java.util.Map;
import p062d.p063a.p064a.p065a.BGAQRCodeUtil;
import p062d.p063a.p064a.p065a.ScanResult;
import p062d.p063a.p064a.p066b.QRCodeDecoder;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.MultiFormatReader;
import p067e.p170j.p222b.PlanarYUVLuminanceSource;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.GlobalHistogramBinarizer;
import p067e.p170j.p222b.p226o.HybridBinarizer;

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
    */
    public ScanResult mo21454a(byte[] bArr, int i, int i2, boolean z) {
        Rect rect;
        Result jVar;
        Exception e;
        PlanarYUVLuminanceSource gVar;
        try {
            try {
                rect = this.f138d.m21470a(i2);
                try {
                    if (rect != null) {
                        gVar = new PlanarYUVLuminanceSource(bArr, i, i2, rect.left, rect.top, rect.width(), rect.height(), false);
                    } else {
                        gVar = new PlanarYUVLuminanceSource(bArr, i, i2, 0, 0, i, i2, false);
                    }
                    jVar = this.f215r.m5920b(new BinaryBitmap(new GlobalHistogramBinarizer(gVar)));
                    if (jVar == null) {
                        try {
                            jVar = this.f215r.m5920b(new BinaryBitmap(new HybridBinarizer(gVar)));
                            if (jVar != null) {
                                BGAQRCodeUtil.m11046a("GlobalHistogramBinarizer 没识别到，HybridBinarizer 能识别到");
                            }
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                            if (jVar != null) {
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    jVar = null;
                }
            } catch (Exception e4) {
                e = e4;
                jVar = null;
                rect = null;
            }
            if (jVar != null) {
                return null;
            }
            String e5 = jVar.m5909e();
            if (TextUtils.isEmpty(e5)) {
                return null;
            }
            BarcodeFormat a = jVar.m5916a();
            BGAQRCodeUtil.m11046a("格式为：" + a.name());
            boolean a2 = m21455a(a);
            if (m21477b() || a2) {
                ResultPoint[] d = jVar.m5910d();
                PointF[] pointFArr = new PointF[d.length];
                int i3 = 0;
                for (ResultPoint kVar : d) {
                    pointFArr[i3] = new PointF(kVar.m5908a(), kVar.m5904b());
                    i3++;
                }
                if (m21479a(pointFArr, rect, a2, e5)) {
                    return null;
                }
            }
            return new ScanResult(e5);
        } finally {
            this.f215r.reset();
        }
    }

    /* renamed from: a */
    public final boolean m21455a(BarcodeFormat barcodeFormat) {
        return m21488a() && barcodeFormat == BarcodeFormat.QR_CODE;
    }
}
