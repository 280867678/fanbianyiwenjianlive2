package com.niming.weipa.p298ui.scan;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.ScanResult;
import cn.bingoogolapple.qrcode.zxing.QRCodeDecoder;
import cn.bingoogolapple.qrcode.zxing.ZXingView;
import com.blankj.utilcode.util.LogUtils;

/* renamed from: com.niming.weipa.ui.scan.CustomZXingView */
/* loaded from: classes2.dex */
public class CustomZXingView extends ZXingView {

    /* renamed from: i */
    private int f31906i = 0;

    public CustomZXingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomZXingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.zxing.ZXingView, cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: a */
    public ScanResult mo7465a(byte[] bArr, int i, int i2, boolean z) {
        if (this.f31906i % 2 != 0) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                bArr[i3] = (byte) (~bArr[i3]);
            }
        }
        this.f31906i++;
        return super.mo7465a(bArr, i, i2, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.zxing.ZXingView, cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: b */
    public ScanResult mo7464b(Bitmap bitmap) {
        LogUtils.m31414b("niming", "===processBitmapData:" + this.f31906i);
        String a = QRCodeDecoder.m33489a(bitmap);
        if (TextUtils.isEmpty(a)) {
            a = QRCodeDecoder.m33489a(m7463c(bitmap));
        }
        return new ScanResult(a);
    }

    /* renamed from: c */
    public Bitmap m7463c(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = ~iArr[i];
        }
        createBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return createBitmap;
    }
}
