package com.niming.weipa.ui.scan;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.e;
import cn.bingoogolapple.qrcode.zxing.ZXingView;
import cn.bingoogolapple.qrcode.zxing.b;
import com.blankj.utilcode.util.LogUtils;

/* loaded from: classes2.dex */
public class CustomZXingView extends ZXingView {
    private int J0 = 0;

    public CustomZXingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.zxing.ZXingView, cn.bingoogolapple.qrcode.core.QRCodeView
    public e a(byte[] bArr, int i, int i2, boolean z) {
        if (this.J0 % 2 != 0) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                bArr[i3] = (byte) (~bArr[i3]);
            }
        }
        this.J0++;
        return super.a(bArr, i, i2, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.zxing.ZXingView, cn.bingoogolapple.qrcode.core.QRCodeView
    public e b(Bitmap bitmap) {
        LogUtils.b("niming", "===processBitmapData:" + this.J0);
        String a2 = b.a(bitmap);
        if (TextUtils.isEmpty(a2)) {
            a2 = b.a(c(bitmap));
        }
        return new e(a2);
    }

    public Bitmap c(Bitmap bitmap) {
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

    public CustomZXingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
