package com.google.zxing.qrcode.decoder;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.qrcode.decoder.g */
/* loaded from: classes.dex */
public final class QRCodeDecoderMetaData {

    /* renamed from: a */
    private final boolean f24501a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public QRCodeDecoderMetaData(boolean z) {
        this.f24501a = z;
    }

    /* renamed from: a */
    public boolean m12300a() {
        return this.f24501a;
    }

    /* renamed from: a */
    public void m12299a(ResultPoint[] lVarArr) {
        if (this.f24501a && lVarArr != null && lVarArr.length >= 3) {
            ResultPoint lVar = lVarArr[0];
            lVarArr[0] = lVarArr[2];
            lVarArr[2] = lVar;
        }
    }
}
