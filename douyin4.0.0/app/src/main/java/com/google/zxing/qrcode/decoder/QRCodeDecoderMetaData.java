package com.google.zxing.qrcode.decoder;

import com.google.zxing.ResultPoint;

/* renamed from: com.google.zxing.qrcode.decoder.g */
/* loaded from: classes2.dex */
public final class QRCodeDecoderMetaData {

    /* renamed from: a */
    private final boolean f26527a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public QRCodeDecoderMetaData(boolean z) {
        this.f26527a = z;
    }

    /* renamed from: a */
    public boolean m14885a() {
        return this.f26527a;
    }

    /* renamed from: a */
    public void m14884a(ResultPoint[] lVarArr) {
        if (this.f26527a && lVarArr != null && lVarArr.length >= 3) {
            ResultPoint lVar = lVarArr[0];
            lVarArr[0] = lVarArr[2];
            lVarArr[2] = lVar;
        }
    }
}
